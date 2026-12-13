package com.library.service;

import java.util.List;

import com.library.dtos.ApiResponse;
import com.library.dtos.BookRequest;
import com.library.dtos.BookResponse;
import com.library.entities.Category;
import com.library.entities.Status;

public interface BookService {
	ApiResponse addBook(Long publisherId, BookRequest req);
	
	List<BookResponse> getBooksByCategoryAndStatus(Category category, Status status);
	
	ApiResponse deleteOutOfStockBooks(Long publisherId);
	
	BookResponse updatePrice(Long publisherId, String title, Double newPrice);
}
