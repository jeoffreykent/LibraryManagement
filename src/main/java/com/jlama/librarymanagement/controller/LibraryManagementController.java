package com.jlama.librarymanagement.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jlama.librarymanagement.model.Book;
import com.jlama.librarymanagement.model.BookDetails;
import com.jlama.librarymanagement.model.BookDetailsResponse;
import com.jlama.librarymanagement.model.BookResponse;
import com.jlama.librarymanagement.model.Response;
import com.jlama.librarymanagement.service.BookService;

@RestController
@RequestMapping("/api/library")
public class LibraryManagementController {
	
	private final BookService bookService;
	
	public LibraryManagementController(BookService bookService) {
		this.bookService = bookService;
	}

	//Input borrower details endpoint
	
	//Input book detail endpoint
	@PostMapping("/books")
	public ResponseEntity<List<BookResponse>> getBooks(@RequestBody Book book) {
		// Logic to add a new book record
		// Call the service layer to handle the business logic
		
		List<BookResponse> books = bookService.getBooks(book);
		return ResponseEntity.ok(books);
	}
	
	@PostMapping("/booksdetails")
	public ResponseEntity<List<BookDetailsResponse>> getBookDetails(@RequestBody Book book) {
		List<BookDetailsResponse> books = bookService.getBookDetails(book);
		return ResponseEntity.ok(books);
	}
	
	@PostMapping("/createbook")
	public ResponseEntity<Response> createBook(@RequestBody Book book) {
		
		Response response = bookService.createBook(book);
		return ResponseEntity.ok(response);
	}
	
	@PostMapping("/createbookdetails")
	public ResponseEntity<Response> createBookDetails(@RequestBody List<BookDetails> bookDetails) {
		
		Response response = bookService.createBookDetails(bookDetails);
		return ResponseEntity.ok(response);
	}
	
	
}
