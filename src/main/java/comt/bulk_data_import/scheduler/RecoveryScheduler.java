package comt.bulk_data_import.scheduler;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import comt.bulk_data_import.dao.ImportJobDao;
import comt.bulk_data_import.entity.ImportJob;

@Component
public class RecoveryScheduler {

    @Autowired
    private ImportJobDao importJobDao;

    /**
     * Runs every 5 minutes.
     */
    @Scheduled(fixedRate = 300000)
    public void recoverInterruptedJobs() {

        List<ImportJob> jobs = importJobDao.getAllJobs();

        for (ImportJob job : jobs) {

            if ("PROCESSING".equalsIgnoreCase(job.getStatus())) {

                job.setStatus("FAILED");
                job.setCompletedAt(LocalDateTime.now());

                importJobDao.saveJob(job);

                System.out.println(
                        "Recovered Interrupted Job : " + job.getId());

            }

        }

    }

}