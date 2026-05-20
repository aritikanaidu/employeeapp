package com.example.employeeapp.exception;

import java.util.HashMap;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice //catches errors thrown in restcontrollers
public class GlobalExceptionHandler {

	@ExceptionHandler(MethodArgumentNotValidException.class)//handle specific exception
	@ResponseStatus(HttpStatus.BAD_REQUEST) //400 - invalid request
	public Map<String, String> handleValidationExceptions(MethodArgumentNotValidException ex)
	{
		Map<String, String> errors=new HashMap<>();
		ex.getBindingResult().getFieldErrors().forEach(error->{errors.put(error.getField(),error.getDefaultMessage());});
		return errors;
	}
}
