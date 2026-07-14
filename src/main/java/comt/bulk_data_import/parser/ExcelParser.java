package comt.bulk_data_import.parser;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import comt.bulk_data_import.entity.ImportRecord;

@Component
public class ExcelParser {

    public List<ImportRecord> parse(MultipartFile file) throws IOException {

        List<ImportRecord> records = new ArrayList<>();

        Workbook workbook = new XSSFWorkbook(file.getInputStream());

        Sheet sheet = workbook.getSheetAt(0);

        Iterator<Row> rows = sheet.iterator();

        if (rows.hasNext()) {
            rows.next();
        }

        while (rows.hasNext()) {

            Row row = rows.next();

            ImportRecord record = new ImportRecord();

            record.setEmployeeName(row.getCell(0).getStringCellValue());
            record.setEmail(row.getCell(1).getStringCellValue());
            record.setDepartment(row.getCell(2).getStringCellValue());
            record.setSalary(row.getCell(3).getNumericCellValue());

            records.add(record);
        }

        workbook.close();

        return records;
    }
}