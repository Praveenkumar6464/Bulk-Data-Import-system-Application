package comt.bulk_data_import.parser;

import java.io.IOException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import comt.bulk_data_import.entity.ImportRecord;

public interface FileParser {

    List<ImportRecord> parse(MultipartFile file) throws IOException;

}
