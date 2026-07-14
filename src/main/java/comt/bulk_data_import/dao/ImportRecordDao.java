package comt.bulk_data_import.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import comt.bulk_data_import.entity.ImportRecord;
import comt.bulk_data_import.repository.ImportRecordRepository;

@Repository
public class ImportRecordDao {

    @Autowired
    private ImportRecordRepository repository;

    public ImportRecord saveRecord(ImportRecord record) {
        return repository.save(record);
    }

    public List<ImportRecord> saveAllRecords(List<ImportRecord> records) {
        return repository.saveAll(records);
    }

    public List<ImportRecord> getAllRecords() {
        return repository.findAll();
    }

    public ImportRecord getRecordById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public List<ImportRecord> getRecordsByJobId(Long jobId) {
        return repository.findByImportJobId(jobId);
    }

    public List<ImportRecord> getSuccessRecords(Long jobId) {
        return repository.findByImportJobIdAndStatus(jobId, "SUCCESS");
    }

    public List<ImportRecord> getFailedRecords(Long jobId) {
        return repository.findByImportJobIdAndStatus(jobId, "FAILED");
    }

    public boolean isDuplicateEmail(String email) {
        return repository.existsByEmail(email);
    }

    public void deleteRecord(Long id) {
        repository.deleteById(id);
    }

}