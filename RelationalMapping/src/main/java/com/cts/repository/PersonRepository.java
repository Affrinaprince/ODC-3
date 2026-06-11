package com.cts.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cts.model.Person;


public interface PersonRepository extends JpaRepository<Person, Integer> {
	
}
