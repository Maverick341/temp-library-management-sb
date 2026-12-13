package com.library.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.library.entities.Publisher;

public interface PublisherRepository extends JpaRepository<Publisher, Long> {
	List<Publisher> findByCountry(String country);
}
