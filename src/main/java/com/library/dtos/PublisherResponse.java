package com.library.dtos;

import java.time.LocalDate;

import com.library.entities.PublisherType;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class PublisherResponse {
	Long id;
	String name; 
	String email; 
	String country; 
	PublisherType publisherType;
	LocalDate effectiveDate;
}
