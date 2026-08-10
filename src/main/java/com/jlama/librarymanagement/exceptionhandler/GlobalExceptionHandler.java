package com.jlama.librarymanagement.exceptionhandler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.jlama.librarymanagement.constant.ResponseStatus;
import com.jlama.librarymanagement.model.Response;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(Exception.class)
    public ResponseEntity<Response> handleException(Exception e) {

        Response response = new Response(
            "Something went wrong",
            ResponseStatus.FAILURE.getValue(),
            ResponseStatus.FAILURE.getCode(),
            e.getMessage()
        );

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(response);
    }
}
