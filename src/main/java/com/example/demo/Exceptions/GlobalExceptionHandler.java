package com.example.demo.Exceptions;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.demo.ApiResponse.ApiResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

	 @ExceptionHandler(RuntimeException.class)
	    public ApiResponse<String> handleException(RuntimeException ex) {
	        return new ApiResponse<String>("ERROR", ex.getMessage(), null);
	    }
}
