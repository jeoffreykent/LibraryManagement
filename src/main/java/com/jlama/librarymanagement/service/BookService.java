package com.jlama.librarymanagement.service;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jlama.librarymanagement.constant.Message;
import com.jlama.librarymanagement.constant.ResponseStatus;
import com.jlama.librarymanagement.entity.MBook;
import com.jlama.librarymanagement.entity.MBookDetails;
import com.jlama.librarymanagement.model.Book;
import com.jlama.librarymanagement.model.BookDetails;
import com.jlama.librarymanagement.model.BookDetailsResponse;
import com.jlama.librarymanagement.model.BookResponse;
import com.jlama.librarymanagement.model.Response;
import com.jlama.librarymanagement.repository.MBookDetailsRepository;
import com.jlama.librarymanagement.repository.MBookRepository;
import com.jlama.librarymanagement.util.JpaUtil;

@Service
public class BookService {
// this class will handle the business logic related to books, such as creating new book records, 
//	updating book information, and managing the book's availability status.
	
	private MBookRepository bookRepository;
	
	private MBookDetailsRepository bookDetailsRepository;
	
	public BookService(MBookRepository bookRepository) {
		this.bookRepository = bookRepository;
	}
	
	public BookService(MBookDetailsRepository bookDetailsRepository) {
		this.bookDetailsRepository = bookDetailsRepository;
	}
	
	public Response createBook(Book book) {
		MBook entity = new MBook();
		BeanUtils.copyProperties(book, entity);
		bookRepository.save(entity);
		
		Response response = new Response(Message.CREATE_BOOK_SUCCESS.getValue(), 
				ResponseStatus.SUCCESS.getValue(), 
				ResponseStatus.SUCCESS.getCode(), 
				null);
		
		return response;
	}
	
	public Response createBookDetails(List<BookDetails> bookDetails) {
		List<MBookDetails> entities = bookDetails.stream()
				.map(details -> {
					MBookDetails entity = new MBookDetails();
					BeanUtils.copyProperties(details, entity);
					return entity;
				})
				.toList();
		
		bookDetailsRepository.saveAll(entities);
		
		Response response = new Response(Message.CREATE_BOOK_SUCCESS.getValue(), 
				ResponseStatus.SUCCESS.getValue(), 
				ResponseStatus.SUCCESS.getCode(), 
				null);
		
		return response;
	}
	
	public void deleteBook(int bookId) {
		bookRepository.deleteById(bookId);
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
	
	// retrieve book records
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
	
	
	//retrieve book detail records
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
