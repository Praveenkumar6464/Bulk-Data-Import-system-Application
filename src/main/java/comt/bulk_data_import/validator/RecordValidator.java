package comt.bulk_data_import.validator;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import comt.bulk_data_import.entity.ImportRecord;
import comt.bulk_data_import.exception.RecordValidationException;

@Component
public class RecordValidator {

    public void validateRecord(ImportRecord record) {

        List<String> errors = new ArrayList<>();

        // Employee Name
        if (record.getEmployeeName() == null ||
                record.getEmployeeName().trim().isEmpty()) {

            errors.add("Employee Name is required");
        }

        // Email
        if (record.getEmail() == null ||
                record.getEmail().trim().isEmpty()) {

            errors.add("Email is required");
        } else if (!record.getEmail()
                .matches("^[A-Za-z0-9+_.-]+@(.+)$")) {

            errors.add("Invalid Email");
        }

        // Department
        if (record.getDepartment() == null ||
                record.getDepartment().trim().isEmpty()) {

            errors.add("Department is required");
        }

        // Salary
        if (record.getSalary() == null ||
                record.getSalary() <= 0) {

            errors.add("Salary must be greater than zero");
        }

        if (!errors.isEmpty()) {
            throw new RecordValidationException(String.join(", ", errors));
        }
    }
}

