package com.jsp.BookMyTicketsAPI.entity;

import java.util.List;

import org.springframework.stereotype.Component;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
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
public class Movie {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY ,generator = "movieId")
	@SequenceGenerator(name = "movieId", initialValue = 1100,  allocationSize = 100, sequenceName = "movieseqId")
	private int movieId ;
	private String movieName ;
	private String genre ;
	private int seats ;
	private double ticketPrice ;
	
	@OneToMany(mappedBy = "movie", fetch = FetchType.LAZY)
	@JsonIgnore
	private List<User> users;


	public Movie(String movieName, String genre, int seats, double ticketPrice, List<User> users) {
		super();
		this.movieName = movieName;
		this.genre = genre;
		this.seats = seats;
		this.ticketPrice = ticketPrice;
		this.users = users;
	}
	
	
}
