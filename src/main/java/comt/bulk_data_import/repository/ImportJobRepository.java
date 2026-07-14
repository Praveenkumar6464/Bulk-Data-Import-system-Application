package comt.bulk_data_import.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import comt.bulk_data_import.entity.ImportJob;

@Repository
public interface ImportJobRepository extends JpaRepository<ImportJob, Long> {

    Optional<ImportJob> findByChecksum(String checksum);

    Optional<ImportJob> findByFileName(String fileName);

}