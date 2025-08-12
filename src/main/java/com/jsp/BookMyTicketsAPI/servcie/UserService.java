package com.jsp.BookMyTicketsAPI.servcie;

import java.util.Optional;

import javax.net.ssl.HttpsURLConnection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.jsp.BookMyTicketsAPI.entity.User;
import com.jsp.BookMyTicketsAPI.exception.UnableToFindUserException;
import com.jsp.BookMyTicketsAPI.exception.UnableTosaveUser;
import com.jsp.BookMyTicketsAPI.repository.UserRepository;
import com.jsp.BookMyTicketsAPI.util.ResponseStructure;

@Service
public class UserService {
	
	@Autowired
	private UserRepository userRepository ;
	
	public ResponseEntity<ResponseStructure<User>> validateUserToSave(User user) {
		
		if(user.getUserName().length() < 3 || !user.getUserEmail().endsWith("@gmail.com")
			    || !isValidPhoneNumber(String.valueOf(user.getUserphno())) 
			    || user.getPassword().length() < 8) {
			
			throw new UnableTosaveUser("Please check the parameters..") ;
		}
		
		User savedUser = userRepository.save(user) ;
		
		ResponseStructure<User> responseStructure = new ResponseStructure<User>() ;
		responseStructure.setStatusCode(HttpStatus.CREATED.value());
		responseStructure.setMessage(HttpStatus.CREATED.getReasonPhrase());
		responseStructure.setData(savedUser);
		
		return new ResponseEntity<>(responseStructure, HttpStatus.CREATED) ;
		
	}
	
	public ResponseEntity<ResponseStructure<User>> findUserById(int id) {
		
		Optional<User> user = userRepository.findById(id) ;
		
		if(user.isEmpty() || !user.isPresent()) 
			throw new UnableToFindUserException("Please check your User Id : "+id) ;
		
		ResponseStructure<User> responseStructure = new ResponseStructure<User>() ;
		responseStructure.setStatusCode(HttpStatus.FOUND.value());
		responseStructure.setMessage("Successfully found your user...");
		responseStructure.setData(user.get());
		
		return new ResponseEntity<>(responseStructure, HttpStatus.CREATED) ;
		
	}
	
	public ResponseEntity<ResponseStructure<User>> updateUserById(int id, User user) {
		
		Optional<User> Olduser = userRepository.findById(id) ;
		
		if(Olduser.isEmpty() || !Olduser.isPresent()) 
			throw new UnableToFindUserException("Please check your : "+id) ;
		
		userRepository.save(user) ;
		
		ResponseStructure<User> responseStructure = new ResponseStructure<User>() ;
		responseStructure.setStatusCode(HttpStatus.OK.value());
		responseStructure.setMessage("Successfully Updated your user...");
		responseStructure.setData(user);
		
		return new ResponseEntity<>(responseStructure, HttpStatus.CREATED) ;
		
	}
	
   public ResponseEntity<ResponseStructure<User>> deleteUserById(int id) {
		
		Optional<User> user = userRepository.findById(id) ;
		
		if(user.isEmpty() || !user.isPresent()) 
			throw new UnableToFindUserException("Please check your : "+id) ;
		
		userRepository.delete(user.get());
		
		ResponseStructure<User> responseStructure = new ResponseStructure<User>() ;
		responseStructure.setStatusCode(HttpStatus.OK.value());
		responseStructure.setMessage("Successfully Removed your user...");
		responseStructure.setData(null);
		
		return new ResponseEntity<>(responseStructure, HttpStatus.OK) ;
		
	}
   
   public static boolean isValidPhoneNumber(String phone) {
      
	   String regex = "^(\\+91|91)?[\\s-]?\\d{5}[\\s-]?\\d{5}$";
       
       return phone.matches(regex);
   }
}
