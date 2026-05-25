package com.aharamOps.aaharaops_backend.exception;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(Exception.class)
    public String handleAllExceptions(Exception ex) {
        // Log the exception (you can use a logging framework like Log4j or SLF4J)
        System.err.println("An error occurred: " + ex.getMessage());
        return "An error occurred: " + ex.getMessage();
    }

    
}
