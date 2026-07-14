package comt.bulk_data_import.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import comt.bulk_data_import.entity.ImportRecord;

@Repository
public interface ImportRecordRepository extends JpaRepository<ImportRecord, Long> {

    List<ImportRecord> findByImportJobId(Long jobId);

    List<ImportRecord> findByImportJobIdAndStatus(Long jobId, String status);

    boolean existsByEmail(String email);

}