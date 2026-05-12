package com.micro.exceptionhandler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionhandler 
{
	@ExceptionHandler(ResourceNotFoundException.class)
  public ResponseEntity<String>exceptionhandler(ResourceNotFoundException ex)
  {
	  return new ResponseEntity<String>(ex.getMessage(),HttpStatus.NOT_FOUND);
  }
}
