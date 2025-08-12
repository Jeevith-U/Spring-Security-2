package com.jsp.BookMyTicketsAPI.entity;

import java.util.List;

import org.springframework.stereotype.Component;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Component
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class User {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int userId ;
	private String userName ;
	private String userEmail ;
	private long userphno ;
	private String password ;
	
	@ManyToOne
	private Movie movie ;

	public User(String userName, String userEmail, long userphno, String password, Movie movie) {
		super();
		this.userName = userName;
		this.userEmail = userEmail;
		this.userphno = userphno;
		this.password = password;
		this.movie = movie;
	}
	
	
}
