package comt.bulk_data_import.entity;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "import_job")
public class ImportJob {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fileName;

    private String checksum;

    private String status;

    private LocalDateTime createdAt;

    private LocalDateTime completedAt;

    private Integer successCount;

    private Integer failureCount;

    @OneToMany(mappedBy = "importJob", cascade = CascadeType.ALL)
    private List<ImportRecord> records;

    public ImportJob() {
    }

    public ImportJob(Long id, String fileName, String checksum, String status,
                     LocalDateTime createdAt, LocalDateTime completedAt,
                     Integer successCount, Integer failureCount,
                     List<ImportRecord> records) {
        this.id = id;
        this.fileName = fileName;
        this.checksum = checksum;
        this.status = status;
        this.createdAt = createdAt;
        this.completedAt = completedAt;
        this.successCount = successCount;
        this.failureCount = failureCount;
        this.records = records;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getCompletedAt() {
        return completedAt;
    }

    public void setCompletedAt(LocalDateTime completedAt) {
        this.completedAt = completedAt;
    }

    public Integer getSuccessCount() {
        return successCount;
    }

    public void setSuccessCount(Integer successCount) {
        this.successCount = successCount;
    }

    public Integer getFailureCount() {
        return failureCount;
    }

    public void setFailureCount(Integer failureCount) {
        this.failureCount = failureCount;
    }

    public List<ImportRecord> getRecords() {
        return records;
    }

    public void setRecords(List<ImportRecord> records) {
        this.records = records;
    }

}