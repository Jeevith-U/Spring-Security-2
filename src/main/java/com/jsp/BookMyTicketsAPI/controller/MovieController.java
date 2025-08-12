package com.jsp.BookMyTicketsAPI.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.BookMyTicketsAPI.entity.Movie;
import com.jsp.BookMyTicketsAPI.servcie.MovieService;
import com.jsp.BookMyTicketsAPI.util.ResponseStructure;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RestController
public class MovieController {
	
	@Autowired
	private MovieService movieService ;
	
	
	@Operation(summary = "Save a new movie",
	           description = "This endpoint saves a new movie to the database. All fields in the request body must be valid. It returns the saved movie wrapped inside a response structure."
	    )
	    @ApiResponses(value = {
	        @ApiResponse(responseCode = "201", description = "Movie saved successfully"),
	        @ApiResponse(responseCode = "400", description = "Invalid movie details provided. Validation failed.")
	    })
	@PostMapping("movies")
	public ResponseEntity<ResponseStructure<Movie>> saveMovie(@RequestBody Movie movie) {
		
		return movieService.validateMovieToSave(movie) ;
	}
	
	@GetMapping("movies")
	public List<Movie> findAllMovies() {
		
		return movieService.findAllMovies() ;
	}
	
	
	@GetMapping("movies/{id}")
	public Movie findMovieById(@PathVariable int id) {
		return movieService.findMovieById(id) ;
	}
	
	@PutMapping("movies/{id}")
	public ResponseEntity<ResponseStructure<Movie>> updateMovieById(@PathVariable int id, 
			                                                        @RequestBody Movie movie) {
		
		return movieService.updateMovieById(id, movie) ;
	}
	
	@DeleteMapping("movies/{id}")
	public ResponseEntity<ResponseStructure<Movie>> deleteMovieById(@PathVariable int id) {
		return movieService.deleteMovieById(id) ;
	}
	
	@PutMapping("movies/{movieId}/{userId}")
	public ResponseEntity<ResponseStructure<Movie>> 
	              addUserToMovie(@PathVariable(value = "movieId") int movieId, 
			                   @PathVariable(value = "userId") int userId) {
		
		return movieService.addUsertoMovie(movieId, userId) ;
	}
	
	@GetMapping("movies/movieName/{movieName}")
	public ResponseEntity<ResponseStructure<Movie>> 
	                    findMovieByMovieName(@PathVariable String movieName) {
		return movieService.findMovieByName(movieName) ;
	}
	
}
