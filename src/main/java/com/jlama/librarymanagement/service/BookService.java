package com.jlama.librarymanagement.service;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jlama.librarymanagement.entity.MBook;
import com.jlama.librarymanagement.model.Book;
import com.jlama.librarymanagement.model.BookDetailsResponse;
import com.jlama.librarymanagement.model.BookResponse;
import com.jlama.librarymanagement.repository.MBookRepository;
import com.jlama.librarymanagement.util.JpaUtil;

@Service
public class BookService {
// this class will handle the business logic related to books, such as creating new book records, 
//	updating book information, and managing the book's availability status.
	
	private MBookRepository bookRepository;
	
	public BookService(MBookRepository bookRepository) {
		this.bookRepository = bookRepository;
	}
	
	public void addBook(Book book) {
		// logic to add a new book record
		/*
		 * MBook mBook = new MBook(book); mBook = bookRepository.save(mBook);
		 */
	}
	
	@Transactional
	public void updateBook(Book book) {
		// logic to update book information
		MBook entity = bookRepository.findById(book.getBookId())
				.orElseThrow(() -> new RuntimeException("Book not found"));
		
		BeanUtils.copyProperties(
				book,
	            entity,
	            JpaUtil.getNullPropertyNames(book));
		
	}
	
	public List<BookResponse> getBooks(Book book) {
		
		Specification<MBook> spec = (root, query, cb) -> cb.conjunction();
		  
		if (book.getBookName() != null) { 
			spec = spec.and((root, query, criteriaBuilder) -> 
				criteriaBuilder.like(root.get("bookName"), "%" + book.getBookName() + "%")); 
		}
		 
		if (book.getAuthor() != null) { 
			spec = spec.and((root, query, criteriaBuilder) -> 
				criteriaBuilder.like(root.get("author"), "%" + book.getAuthor() + "%")); 
		}
		  
		if (book.getDescription() != null) { 
			spec = spec.and((root, query, criteriaBuilder) -> 
				criteriaBuilder.like(root.get("description"), "%" + book.getDescription() + "%")); 
		}
		  
		if (book.getGenre() != 0) { 
			spec = spec.and((root, query, criteriaBuilder) ->
				criteriaBuilder.equal(root.get("genre"), book.getGenre())); 
		}
		
		List<MBook> books = bookRepository.findAll(spec);
		
		List<BookResponse> bookResponses = books.stream()
				.map(BookResponse::new)
				.toList();
		
		return bookResponses;
	}
	
	public List<BookDetailsResponse> getBookDetails(Book book) {
		Specification<MBook> spec = (root, query, cb) -> cb.conjunction();
		
		if (book.getBookId() != 0) { 
			spec = spec.and((root, query, criteriaBuilder) ->
				criteriaBuilder.equal(root.get("id"), book.getBookId())); 
		}
		
		List<MBook> books = bookRepository.findAll(spec);
		
		List<BookDetailsResponse> bookDetailsResponses = books.stream()
				.map(BookDetailsResponse::new)
				.toList();
		
		return bookDetailsResponses;
	}
}
