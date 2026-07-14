package comt.bulk_data_import.service;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import comt.bulk_data_import.dao.ImportJobDao;
import comt.bulk_data_import.dao.ImportRecordDao;
import comt.bulk_data_import.dto.response.ImportSummaryResponse;
import comt.bulk_data_import.entity.ImportJob;
import comt.bulk_data_import.entity.ImportRecord;
import comt.bulk_data_import.exception.DuplicateFileException;
import comt.bulk_data_import.util.FileChecksumUtil;

@Service
public class ImportService {

    @Autowired
    private CsvImportService csvImportService;

    @Autowired
    private ExcelImportService excelImportService;

    @Autowired
    private ValidationService validationService;

    @Autowired
    private ImportJobDao jobDao;

    @Autowired
    private ImportRecordDao recordDao;

    @Autowired
    private FileChecksumUtil checksumUtil;

//    @Async
    public ImportSummaryResponse importFile(MultipartFile file) throws IOException {

        String checksum = checksumUtil.generateChecksum(file);

        Optional<ImportJob> existingJob =
                jobDao.getJobByChecksum(checksum);

        if (existingJob.isPresent()) {

            throw new DuplicateFileException(
                    "This file has already been imported.");

        }

        ImportJob job = new ImportJob();

        job.setFileName(file.getOriginalFilename());
        job.setChecksum(checksum);
        job.setStatus("PROCESSING");
        job.setCreatedAt(LocalDateTime.now());

        job = jobDao.saveJob(job);

        List<ImportRecord> records;

        if (file.getOriginalFilename().endsWith(".csv")) {

            records = csvImportService.parse(file);

        } else {

            records = excelImportService.parse(file);

        }

        int success = 0;
        int failed = 0;

        for (ImportRecord record : records) {

            try {

                validationService.validate(record);

                record.setImportJob(job);
                record.setStatus("SUCCESS");

                recordDao.saveRecord(record);

                success++;

            } catch (Exception ex) {

                record.setImportJob(job);
                record.setStatus("FAILED");
                record.setErrorMessage(ex.getMessage());

                recordDao.saveRecord(record);

                failed++;

            }

        }

        job.setStatus("COMPLETED");

        jobDao.saveJob(job);

        ImportSummaryResponse response =
                new ImportSummaryResponse();

        response.setJobId(job.getId());
        response.setFileName(job.getFileName());
        response.setTotalRecords(records.size());
        response.setSuccessRecords(success);
        response.setFailedRecords(failed);
        response.setStatus(job.getStatus());

        return response;

    }

}