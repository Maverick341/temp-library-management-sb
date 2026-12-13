package com.library.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.library.dtos.BookResponse;
import com.library.entities.Category;
import com.library.entities.Status;
import com.library.service.BookService;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/books")
@RequiredArgsConstructor
public class BookController {
	private final BookService bookService;
	
	@GetMapping
	@Operation(description = "Get Available books by Category")
    public ResponseEntity<List<BookResponse>> getBooks(
            @RequestParam Category category,
            @RequestParam(defaultValue = "AVAILABLE")
            Status status) {

        return ResponseEntity.ok(
                bookService.getBooksByCategoryAndStatus(
                        category, status));
    }
}
