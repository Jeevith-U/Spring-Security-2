package com.jsp.BookMyTicketsAPI.servcie;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.jsp.BookMyTicketsAPI.entity.Movie;
import com.jsp.BookMyTicketsAPI.entity.User;
import com.jsp.BookMyTicketsAPI.exception.UnableToFindMovieException;
import com.jsp.BookMyTicketsAPI.exception.UnableToFindUserException;
import com.jsp.BookMyTicketsAPI.exception.UnableTosaveMovie;
import com.jsp.BookMyTicketsAPI.repository.MovieRepository;
import com.jsp.BookMyTicketsAPI.repository.UserRepository;
import com.jsp.BookMyTicketsAPI.util.ResponseStructure;

@Service
public class MovieService {

	@Autowired
	private MovieRepository movieRepository;

	@Autowired
	private UserRepository userRepository;

	private Logger logger = LoggerFactory.getLogger(MovieService.class);

	public ResponseEntity<ResponseStructure<Movie>> validateMovieToSave(Movie movie) {

		if (movie.getMovieName().length() < 3 || movie.getSeats() <= 100) {

			throw new UnableTosaveMovie("Please check the parameters..");
		}

		Movie savedMovie = movieRepository.save(movie);

		ResponseStructure<Movie> responseStructure = new ResponseStructure<Movie>();
		responseStructure.setStatusCode(HttpStatus.CREATED.value());
		responseStructure.setMessage(HttpStatus.CREATED.getReasonPhrase());
		responseStructure.setData(savedMovie);

		return new ResponseEntity<>(responseStructure, HttpStatus.CREATED);

	}

	public Movie findMovieById(int id) {

		/*
		 * Optional<Movie> movie = movieRepository.findById(id) ;
		 * 
		 * if(movie.isEmpty() || !movie.isPresent()) throw new
		 * UnableToFindMovieException("Please check your : "+id) ;
		 * 
		 * ResponseStructure<Movie> responseStructure = new ResponseStructure<Movie>() ;
		 * responseStructure.setStatusCode(HttpStatus.FOUND.value());
		 * responseStructure.setMessage("Successfully found your movie...");
		 * responseStructure.setData(movie.get());
		 * 
		 * return new ResponseEntity<>(responseStructure, HttpStatus.FOUND) ;
		 */
		
		logger.info("Movie Found with ID : "+id) ;
		
		return movieRepository.findById(id).get() ;

	}

	public ResponseEntity<ResponseStructure<Movie>> updateMovieById(int id, Movie movie) {

		Optional<Movie> Oldmovie = movieRepository.findById(id);

		if (Oldmovie.isEmpty() || !Oldmovie.isPresent())
			throw new UnableToFindMovieException("Please check your : " + id);

		movieRepository.save(movie);

		ResponseStructure<Movie> responseStructure = new ResponseStructure<Movie>();
		responseStructure.setStatusCode(HttpStatus.OK.value());
		responseStructure.setMessage("Successfully Updated your movie...");
		responseStructure.setData(movie);

		return new ResponseEntity<>(responseStructure, HttpStatus.OK);

	}

	public ResponseEntity<ResponseStructure<Movie>> deleteMovieById(int id) {

		Optional<Movie> movie = movieRepository.findById(id);

		if (movie.isEmpty() || !movie.isPresent())
			throw new UnableToFindMovieException("Please check your : " + id);

		movieRepository.delete(movie.get());

		ResponseStructure<Movie> responseStructure = new ResponseStructure<Movie>();
		responseStructure.setStatusCode(HttpStatus.OK.value());
		responseStructure.setMessage("Successfully Removed your movie...");
		responseStructure.setData(null);

		return new ResponseEntity<>(responseStructure, HttpStatus.OK);

	}

	public ResponseEntity<ResponseStructure<Movie>> addUsertoMovie(int movieId, int userId) {

		Optional<Movie> movie = movieRepository.findById(movieId);

		Optional<User> user = userRepository.findById(userId);

		if (movie.isEmpty() || !movie.isPresent())
			throw new UnableToFindMovieException("Please check your movieId: " + movieId);

		if (user.isEmpty() || !user.isPresent())
			throw new UnableToFindUserException("Unable to find userId: " + userId);

		Movie movie1 = movie.get();
		User user1 = user.get();

		if (movie.get().getUsers().size() >= movie.get().getSeats())
			throw new RuntimeException("Movie is full can't book");

		user1.setMovie(movie1);
		userRepository.save(user1);

		List<User> users = movie1.getUsers();
		if (users == null)
			users = new ArrayList<>();
		users.add(user1);
		movie1.setUsers(users);

		ResponseStructure<Movie> responseStructure = new ResponseStructure<>();
		responseStructure.setStatusCode(HttpStatus.OK.value());
		responseStructure.setMessage(HttpStatus.OK.getReasonPhrase());
		responseStructure.setData(movie1);

		return new ResponseEntity<>(responseStructure, HttpStatus.OK);
	}

	public ResponseEntity<ResponseStructure<Movie>> findMovieByName(String movieName) {

		Optional<Movie> movie = movieRepository.findByMovieName(movieName);

		if (movie.isEmpty() || !movie.isPresent())
			throw new UnableToFindMovieException("Please check your : " + movieName);

		ResponseStructure<Movie> responseStructure = new ResponseStructure<Movie>();
		responseStructure.setStatusCode(HttpStatus.FOUND.value());
		responseStructure.setMessage("Successfully found your movie...");
		responseStructure.setData(movie.get());

		return new ResponseEntity<>(responseStructure, HttpStatus.FOUND);

	}

	public List<Movie> findAllMovies() {

		logger.info("Serving the front end request");

		return movieRepository.findAll() ;
	}

}
