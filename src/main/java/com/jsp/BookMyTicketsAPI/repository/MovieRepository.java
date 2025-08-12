package com.jsp.BookMyTicketsAPI.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jsp.BookMyTicketsAPI.entity.Movie;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Integer>{
	
	Optional<Movie> findByMovieName(String name) ;
	
	Optional<Movie> findByGenre(String genre) ;
}
