package comt.bulk_data_import.util;

import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

@Component
public class FileReaderUtil {

    public boolean isCsv(MultipartFile file) {

        String name = file.getOriginalFilename();

        return name != null && name.toLowerCase().endsWith(".csv");

    }

    public boolean isExcel(MultipartFile file) {

        String name = file.getOriginalFilename();

        return name != null &&
                (name.toLowerCase().endsWith(".xlsx")
                        || name.toLowerCase().endsWith(".xls"));

    }

}