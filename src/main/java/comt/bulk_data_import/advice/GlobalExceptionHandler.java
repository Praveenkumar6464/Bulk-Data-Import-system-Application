package comt.bulk_data_import.advice;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import comt.bulk_data_import.dto.response.ApiResponse;
import comt.bulk_data_import.exception.DuplicateFileException;
import comt.bulk_data_import.exception.ImportJobNotFoundException;
import comt.bulk_data_import.exception.InvalidFileException;
import comt.bulk_data_import.exception.RecordValidationException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DuplicateFileException.class)
    public ResponseEntity<ApiResponse> handleDuplicateFile(
            DuplicateFileException ex) {

        return new ResponseEntity<>(
                new ApiResponse(ex.getMessage()),
                HttpStatus.CONFLICT);
    }

    @ExceptionHandler(ImportJobNotFoundException.class)
    public ResponseEntity<ApiResponse> handleJobNotFound(
            ImportJobNotFoundException ex) {

        return new ResponseEntity<>(
                new ApiResponse(ex.getMessage()),
                HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(InvalidFileException.class)
    public ResponseEntity<ApiResponse> handleInvalidFile(
            InvalidFileException ex) {

        return new ResponseEntity<>(
                new ApiResponse(ex.getMessage()),
                HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(RecordValidationException.class)
    public ResponseEntity<ApiResponse> handleValidation(
            RecordValidationException ex) {

        return new ResponseEntity<>(
                new ApiResponse(ex.getMessage()),
                HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse> handleException(
            Exception ex) {

        return new ResponseEntity<>(
                new ApiResponse(ex.getMessage()),
                HttpStatus.INTERNAL_SERVER_ERROR);
    }
}