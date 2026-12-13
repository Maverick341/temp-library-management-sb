package com.library.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.library.custom_exceptions.ResourceNotFoundException;
import com.library.dtos.ApiResponse;
import com.library.dtos.BookRequest;
import com.library.dtos.BookResponse;
import com.library.entities.Book;
import com.library.entities.Category;
import com.library.entities.Publisher;
import com.library.entities.Status;
import com.library.repository.BookRepository;
import com.library.repository.PublisherRepository;

import lombok.RequiredArgsConstructor;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {
	private final BookRepository bookRepository;
	private final PublisherRepository publisherRepository;
	private final ModelMapper modelMapper;
	
	@Override
	@Transactional
	public ApiResponse addBook(Long publisherId, BookRequest req) {
		Publisher publisher = publisherRepository.findById(publisherId)
				.orElseThrow(()-> new ResourceNotFoundException("Invalid Publisher Id"));
		
		Book book = modelMapper.map(req, Book.class);
		book.setPublisher(publisher);
		
		Book savedBook = bookRepository.save(book);
		
		
		return new ApiResponse(
	            "SUCCESS",
	            "Book added successfully with ID: " + savedBook.getId()
	    );
	}
	
	@Override
	public List<BookResponse> getBooksByCategoryAndStatus(Category category, Status status) {
        return bookRepository.findByCategoryAndStatus(category, status)
                .stream().map(bookResponse -> modelMapper.map(bookResponse, BookResponse.class)).toList();
    }

	@Override
	@Transactional
	public ApiResponse deleteOutOfStockBooks(Long publisherId) {
		if(!publisherRepository.existsById(publisherId)) {
			throw new ResourceNotFoundException("Publisher not found with id " + publisherId);
		}
		int count = bookRepository.deleteByPublisherIdAndStatus(publisherId, Status.OUT_OF_STOCK);
		return new ApiResponse(
				"SUCCESS",
				"Out of stock books deleted successfully with count: "+count
		);
	}

	@Override
	@Transactional
	public BookResponse updatePrice(Long publisherId, String title, Double newPrice) {
		if(!publisherRepository.existsById(publisherId)) {
			throw new ResourceNotFoundException("Publisher not found with id " + publisherId);
		}
		Book book =  bookRepository.findByPublisherIdAndTitle(publisherId, title).orElseThrow(() ->  new ResourceNotFoundException("Book '" + title + "' not found for publisher id " + publisherId));
		book.setPrice(newPrice);
		
		return modelMapper.map(bookRepository.save(book), BookResponse.class);
	}
}
