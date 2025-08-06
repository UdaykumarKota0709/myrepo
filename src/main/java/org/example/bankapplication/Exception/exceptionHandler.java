package org.example.bankapplication.Exception;

import org.example.bankapplication.Model.ExceptionPayload;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class exceptionHandler {
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public String exceptionHandler(Exception e) {
        return errorPayLoad(e);
    }

    private String errorPayLoad(Exception e) {
        return new ExceptionPayload(e.getMessage()).toString();
    }
}
