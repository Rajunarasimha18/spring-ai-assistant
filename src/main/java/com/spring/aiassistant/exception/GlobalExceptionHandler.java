package com.spring.aiassistant.exception;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    
		@ExceptionHandler(IllegalArgumentException.class)
	    public ResponseEntity<CommonException> handleIllegalArgumentException(IllegalArgumentException e) {
			CommonException error = new CommonException("BAD_REQUEST", e.getMessage());
	        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
	    }

	    @ExceptionHandler(RuntimeException.class)
	    public ResponseEntity<CommonException> handleRuntimeException(RuntimeException e) {
	    	CommonException error = new CommonException("ERROR", e.getMessage());
	        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
	    }
}