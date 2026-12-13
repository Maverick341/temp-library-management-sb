package com.library.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.library.dtos.ApiResponse;
import com.library.dtos.BookRequest;
import com.library.dtos.BookResponse;
import com.library.dtos.PriceUpdateRequest;
import com.library.service.BookService;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/publishers/{publisherId}/books")
@RequiredArgsConstructor
public class PublisherBookController {
	private final BookService bookService;
	
	@PostMapping
	@Operation(description = "Add book with an existing publisher")
	public ResponseEntity<ApiResponse> submitBook(@PathVariable Long publisherId, @Valid @RequestBody BookRequest req) {
		return ResponseEntity
				.status(HttpStatus.CREATED)
				.body(bookService.addBook(publisherId, req));
	}
	
	@DeleteMapping
	@Operation(description = "Delete Out of stock books belonging to the publisher")
	public ResponseEntity<ApiResponse> removeOutOfStockBooks(@PathVariable Long publisherId) {
		return ResponseEntity.ok(bookService.deleteOutOfStockBooks(publisherId));
	}
	
	@PatchMapping
	@Operation(description = "Update the price of book with new price")
	public ResponseEntity<BookResponse> updatePrice(@PathVariable Long publisherId, @Valid @RequestBody PriceUpdateRequest request) {
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(bookService.updatePrice(publisherId, request.getTitle(), request.getNewPrice()));
	}
}
