package comt.bulk_data_import.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import comt.bulk_data_import.entity.ImportRecord;
import comt.bulk_data_import.validator.RecordValidator;

@Service
public class ValidationService {

    @Autowired
    private RecordValidator validator;

    public void validate(ImportRecord record) {
        validator.validateRecord(record);
    }

}
