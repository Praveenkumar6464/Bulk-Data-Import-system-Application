package comt.bulk_data_import.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import comt.bulk_data_import.dao.ImportJobDao;
import comt.bulk_data_import.dao.ImportRecordDao;
import comt.bulk_data_import.dto.response.ImportSummaryResponse;
import comt.bulk_data_import.entity.ImportJob;
import comt.bulk_data_import.entity.ImportRecord;
import comt.bulk_data_import.exception.ImportJobNotFoundException;
import comt.bulk_data_import.service.ImportService;

@RestController
@RequestMapping("/api/import")
public class ImportController {

    @Autowired
    private ImportService importService;

    @Autowired
    private ImportJobDao jobDao;

    @Autowired
    private ImportRecordDao recordDao;

    /**
     * Upload CSV / Excel File
     */
    @PostMapping(value="/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ImportSummaryResponse> uploadFile(
            @RequestParam("file") MultipartFile file) throws IOException {

        return ResponseEntity.ok(importService.importFile(file));

    }

    /**
     * Get All Import Jobs
     */
    @GetMapping("/jobs")
    public ResponseEntity<List<ImportJob>> getAllJobs() {

        return ResponseEntity.ok(jobDao.getAllJobs());

    }

    /**
     * Get Import Job By Id
     */
    @GetMapping("/jobs/{id}")
    public ResponseEntity<ImportJob> getJob(
            @PathVariable Long id) {

        ImportJob job = jobDao.getJobById(id);

        if (job == null) {
            throw new ImportJobNotFoundException("Import Job Not Found");
        }

        return ResponseEntity.ok(job);

    }

    /**
     * Get Records By Job Id
     */
    @GetMapping("/records/{jobId}")
    public ResponseEntity<List<ImportRecord>> getRecords(
            @PathVariable Long jobId) {

        return ResponseEntity.ok(recordDao.getRecordsByJobId(jobId));

    }

    /**
     * Get Successful Records
     */
    @GetMapping("/records/success/{jobId}")
    public ResponseEntity<List<ImportRecord>> getSuccessRecords(
            @PathVariable Long jobId) {

        return ResponseEntity.ok(recordDao.getSuccessRecords(jobId));

    }

    /**
     * Get Failed Records
     */
    @GetMapping("/records/failed/{jobId}")
    public ResponseEntity<List<ImportRecord>> getFailedRecords(
            @PathVariable Long jobId) {

        return ResponseEntity.ok(recordDao.getFailedRecords(jobId));

    }

}