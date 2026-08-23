package com.devasthanam.devasthanam_backend.exception;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ExceptionResponse> handleRuntimeException(
            RuntimeException ex) {


        ExceptionResponse response =
                new ExceptionResponse(
                        HttpStatus.NOT_FOUND.value(),
                        ex.getMessage()
                );


        return new ResponseEntity<>(
                response,
                HttpStatus.NOT_FOUND
        );

    }

}