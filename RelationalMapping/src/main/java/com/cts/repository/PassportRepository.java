package com.cts.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cts.model.Passport;


public interface PassportRepository extends JpaRepository<Passport, Integer> {

}
