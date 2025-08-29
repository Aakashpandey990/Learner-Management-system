package com.example.demo.exception;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
     
	@ResponseStatus(code = HttpStatus.NOT_FOUND)
	@ExceptionHandler(IdNotFoundException.class)
	public String deletionExceptionHandler(IdNotFoundException ex) {
	
		return ex.getLocalizedMessage();
	}
	
	@ResponseStatus(code = HttpStatus.CREATED)
	@ExceptionHandler(NotCreateException.class)
	public String creationExceptionHandler(Exception ex) {
		
		return ex.getLocalizedMessage();
	}
	
	@ResponseStatus(code = HttpStatus.BAD_REQUEST)
	@ExceptionHandler(DataIntegrityViolationException.class)
	public String uniqueNameExceptionHandler(Exception ex) {
		
		return "Unique naam daalo naaaaaaa!";
	}
	
	@ResponseStatus(code = HttpStatus.BAD_REQUEST)
	@ExceptionHandler(LearnerNotFoundException.class)
	public String gettingExceptionHandler(LearnerNotFoundException ex) {
		
		return ex.getLocalizedMessage();
	}
	
	@ResponseStatus(code = HttpStatus.CREATED)
	@ExceptionHandler(NotUpdateException.class)
	public String updationExceptionHandler(NotUpdateException ex) {
		
		return ex.getLocalizedMessage();
	}
	
}
