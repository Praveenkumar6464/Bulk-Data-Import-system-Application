package comt.bulk_data_import.dto.request;

import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.constraints.NotNull;

public class ImportRequest {

    @NotNull(message = "File is required")
    private MultipartFile file;

    public ImportRequest() {
    }

    public MultipartFile getFile() {
        return file;
    }

    public void setFile(MultipartFile file) {
        this.file = file;
    }

}