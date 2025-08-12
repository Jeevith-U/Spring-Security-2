package com.jsp.BookMyTicketsAPI.exceptionHandler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.jsp.BookMyTicketsAPI.exception.UnableToFindMovieException;
import com.jsp.BookMyTicketsAPI.exception.UnableToFindUserException;
import com.jsp.BookMyTicketsAPI.exception.UnableTosaveMovie;
import com.jsp.BookMyTicketsAPI.exception.UnableTosaveUser;
import com.jsp.BookMyTicketsAPI.util.ResponseStructure;

@RestControllerAdvice
public class ApplicationExceptionHandler {
	
	@ExceptionHandler(value =  UnableTosaveMovie.class)
	public ResponseEntity<com.jsp.BookMyTicketsAPI.util.ResponseStructure<String>> handelUnableTosaveMovie
	                                                  (UnableTosaveMovie exception){
		
		ResponseStructure<String> response = new ResponseStructure<String>() ;
		
		response.setStatusCode(HttpStatus.BAD_REQUEST.value());
		response.setMessage(exception.getMessage());
		response.setData("Unable to save the Movie check the parameters");
		
		return new ResponseEntity<ResponseStructure<String>>(response, HttpStatus.BAD_REQUEST) ;
	}
	
	@ExceptionHandler(value =  UnableTosaveUser.class)
	public ResponseEntity<com.jsp.BookMyTicketsAPI.util.ResponseStructure<String>> handelUnableTosaveUser
	                                                  (UnableTosaveUser exception){
		
		ResponseStructure<String> response = new ResponseStructure<String>() ;
		
		response.setStatusCode(HttpStatus.BAD_REQUEST.value());
		response.setMessage(exception.getMessage());
		response.setData("Unable to save the Movie check the parameters");
		
		return new ResponseEntity<ResponseStructure<String>>(response, HttpStatus.BAD_REQUEST) ;
	}
	
	@ExceptionHandler(value =  UnableToFindMovieException.class)
	public ResponseEntity<ResponseStructure<String>> handelUnableToFindMovieException(UnableToFindMovieException exception){
		
		ResponseStructure<String> response = new ResponseStructure<String>() ;
		
		response.setStatusCode(HttpStatus.NOT_FOUND.value());
		response.setMessage(exception.getMessage());
		response.setData("Unable to find the movie check your ID");
		
		return new ResponseEntity<ResponseStructure<String>>(response, HttpStatus.NOT_FOUND) ;
	}
	
	@ExceptionHandler(value =  UnableToFindUserException.class)
	public ResponseEntity<ResponseStructure<String>> handelUnableToFindUserException(UnableToFindUserException exception){
		
		ResponseStructure<String> response = new ResponseStructure<String>() ;
		
		response.setStatusCode(HttpStatus.NOT_FOUND.value());
		response.setMessage(exception.getMessage());
		response.setData("Unable to find the movie check your ID");
		
		return new ResponseEntity<ResponseStructure<String>>(response, HttpStatus.NOT_FOUND) ;
	}
}
