package com.library.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.library.dtos.PublisherResponse;
import com.library.service.PublisherService;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/publishers")
@RequiredArgsConstructor
public class PublisherController {
	private final PublisherService publisherService;

	@GetMapping
	@Operation(description = "Get Publishers by Country")
	public ResponseEntity<List<PublisherResponse>> getPublishersByCountry(@RequestParam String country) {
		List<PublisherResponse> publishers = publisherService.getPublishersByCountry(country);
	    
	    if (publishers.isEmpty()) {
	        return ResponseEntity.noContent().build(); // 204 No Content
	    }
	    return ResponseEntity.ok(publishers); // 200 OK

	}

}
