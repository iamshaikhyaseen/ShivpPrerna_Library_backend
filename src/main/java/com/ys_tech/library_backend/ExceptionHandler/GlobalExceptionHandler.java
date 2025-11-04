package com.ys_tech.library_backend.ExceptionHandler;

import com.ys_tech.library_backend.model.Book;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(GlobalException.class)
    public ResponseEntity<String> handleBookException(GlobalException globalException){
        return new ResponseEntity<String>(globalException.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
