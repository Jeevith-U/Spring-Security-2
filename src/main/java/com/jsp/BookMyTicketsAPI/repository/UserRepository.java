package com.jsp.BookMyTicketsAPI.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.BookMyTicketsAPI.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {

}
