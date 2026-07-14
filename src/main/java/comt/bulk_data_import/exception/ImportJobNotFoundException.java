package comt.bulk_data_import.exception;

public class ImportJobNotFoundException extends RuntimeException {

    public ImportJobNotFoundException(String message) {
        super(message);
    }

}