package org.example.account_ledger.exceptions;

import jakarta.persistence.OptimisticLockException;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.net.URI;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

//    @ExceptionHandler(ResourceNotFoundException.class)
//    public ProblemDetail handleResourceNotFoundException(ResourceNotFoundException ex) {
//        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
//        problemDetail.setTitle("Entity Not Found");
//        problemDetail.setType(URI.create("https://example.com/not-found"));
//        return problemDetail;
//    }

    @ExceptionHandler(OptimisticLockingFailureException.class)
    public ProblemDetail handleOptimisticLockException(OptimisticLockingFailureException ex) {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, ex.getMessage());
        problemDetail.setTitle("DB Error");
        problemDetail.setType(URI.create("https://example.com/not-found"));
        return problemDetail;
    }


//    @ExceptionHandler(ObjectOptimisticLockingFailureException.class)
//    @ResponseStatus(HttpStatus.CONFLICT)
//    public Map<String, String> handleConflict(ObjectOptimisticLockingFailureException ex) {
//        Map<String, String> error = new HashMap<>();
//        error.put("message", "Update conflict detected. Please refresh and apply your changes again.");
//        error.put("entity", ex.getPersistentClass().getSimpleName());
//        error.put("id", String.valueOf(ex.getIdentifier()));
//        return error;
//    }

    @ExceptionHandler(CustomBadRequestException.class)
    public ProblemDetail handleCustomBadRequestException(CustomBadRequestException ex) {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, ex.getMessage());
        problemDetail.setTitle("Bad Request");
        problemDetail.setType(URI.create("https://example.com/not-found"));
        return problemDetail;
    }

    @ExceptionHandler(Exception.class)
    public ProblemDetail handleException(Exception ex) {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.INTERNAL_SERVER_ERROR, ex.getMessage());
        problemDetail.setTitle("Internal Server Error");
        problemDetail.setType(URI.create("https://grazac.com/internal-server-error"));
        return problemDetail;
    }

}