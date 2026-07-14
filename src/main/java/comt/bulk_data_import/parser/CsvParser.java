package comt.bulk_data_import.parser;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVRecord;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import comt.bulk_data_import.entity.ImportRecord;

@Component
public class CsvParser {

    public List<ImportRecord> parse(MultipartFile file) throws IOException {

        List<ImportRecord> records = new ArrayList<>();

        BufferedReader reader =
                new BufferedReader(
                        new InputStreamReader(file.getInputStream()));

        Iterable<CSVRecord> csvRecords =
                CSVFormat.DEFAULT
//                        .withFirstRecordAsHeader()
                        .parse(reader);

        for (CSVRecord csvRecord : csvRecords) {

            ImportRecord record = new ImportRecord();

            record.setEmployeeName(csvRecord.get("EmployeeName"));
            record.setEmail(csvRecord.get("Email"));
            record.setDepartment(csvRecord.get("Department"));
            record.setSalary(Double.parseDouble(csvRecord.get("Salary")));

            records.add(record);
        }

        return records;
    }
}