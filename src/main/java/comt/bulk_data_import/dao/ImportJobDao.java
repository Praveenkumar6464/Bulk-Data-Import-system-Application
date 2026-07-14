package comt.bulk_data_import.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import comt.bulk_data_import.entity.ImportJob;
import comt.bulk_data_import.repository.ImportJobRepository;

@Repository
public class ImportJobDao {

    @Autowired
    private ImportJobRepository repository;

    public ImportJob saveJob(ImportJob job) {
        return repository.save(job);
    }

    public List<ImportJob> getAllJobs() {
        return repository.findAll();
    }

    public ImportJob getJobById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Optional<ImportJob> getJobByChecksum(String checksum) {
        return repository.findByChecksum(checksum);
    }

    public Optional<ImportJob> getJobByFileName(String fileName) {
        return repository.findByFileName(fileName);
    }

    public void deleteJob(Long id) {
        repository.deleteById(id);
    }

}