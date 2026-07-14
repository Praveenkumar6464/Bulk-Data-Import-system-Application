package comt.bulk_data_import.service;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import comt.bulk_data_import.entity.ImportRecord;
import comt.bulk_data_import.parser.ExcelParser;

@Service
public class ExcelImportService {

    @Autowired
    private ExcelParser parser;

    public List<ImportRecord> parse(MultipartFile file) throws IOException {

        return parser.parse(file);

    }

}