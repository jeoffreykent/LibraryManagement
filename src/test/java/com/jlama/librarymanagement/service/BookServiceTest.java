package com.jlama.librarymanagement.service;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.jpa.domain.Specification;

import com.jlama.librarymanagement.entity.MBook;
import com.jlama.librarymanagement.entity.MBookDetails;
import com.jlama.librarymanagement.model.Book;
import com.jlama.librarymanagement.model.BookDetailsResponse;
import com.jlama.librarymanagement.model.BookResponse;
import com.jlama.librarymanagement.model.Response;
import com.jlama.librarymanagement.repository.MBookRepository;

@ExtendWith(MockitoExtension.class)
public class BookServiceTest {

	@Mock
	private MBookRepository bookRepository;
	
	@InjectMocks
	private BookService bookService;
	
	@Test
	void testGetBooks() {
		List<MBook> mBooks = new ArrayList<MBook>();
		MBook mBook = new MBook();
		mBook.setId(1);
		mBook.setBookName("The Alchemist");
		mBook.setAuthor("Paulo Coelho");
		mBook.setNumberOfCopy(2);
		mBook.setDescription("A novel about a shepherd's journey to find treasure.");
		mBook.setGenre(1);
		
		mBooks.add(mBook);
		
		when(bookRepository.findAll(any(Specification.class))).thenReturn(mBooks);
		
		Book book = new Book();
		book.setBookName("The Alchemist");
		
		List<BookResponse> response = bookService.getBooks(book);
		
		assertNotNull(response);
	}
	
	@Test
	void testGetBookDetails() {
		List<MBook> mBooks = new ArrayList<MBook>();
		MBook mBook = new MBook();
		mBook.setId(1);
		mBook.setBookName("The Alchemist");
		mBook.setAuthor("Paulo Coelho");
		mBook.setNumberOfCopy(2);
		mBook.setDescription("A novel about a shepherd's journey to find treasure.");
		mBook.setGenre(1);
		
		List<MBookDetails> bookDetails = new ArrayList<MBookDetails>();
		MBookDetails mBookDetails = new MBookDetails();
		mBookDetails.setId(1);
		mBookDetails.setSerialNumber(123455);
		mBookDetails.setRemarks("Good condition");
		mBookDetails.setStatus(1);
		bookDetails.add(mBookDetails);
		
		MBookDetails mBookDetails2 = new MBookDetails();
		mBookDetails2.setId(1);
		mBookDetails2.setSerialNumber(123455);
		mBookDetails2.setRemarks("Good condition");
		mBookDetails2.setStatus(1);
		bookDetails.add(mBookDetails2);
		
		mBook.setBookDetails(bookDetails);
		
		mBooks.add(mBook);
		when(bookRepository.findAll(any(Specification.class))).thenReturn(mBooks);
		
		Book book = new Book();
		book.setBookId(1);
		
		List<BookDetailsResponse> response = bookService.getBookDetails(book);
		
		assertNotNull(response);
	}
	
	@Test
	void testAddBook() {
		MBook mBook = new MBook();
		mBook.setId(1);
		mBook.setBookName("The Alchemist");
		mBook.setAuthor("Paulo Coelho");
		mBook.setNumberOfCopy(2);
		mBook.setDescription("A novel about a shepherd's journey to find treasure.");
		mBook.setGenre(1);
		
		when(bookRepository.save(any(MBook.class))).thenReturn(mBook);
		
		Book book = new Book();
		book.setBookName("The Alchemist");
		book.setAuthor("Paulo Coelho");
		book.setNumberOfCopy(2);
		book.setDescription("A novel about a shepherd's journey to find treasure.");
		book.setGenre(1);
		
		Response response = bookService.createBook(book);
		
		assertNotNull(response);
	}
}
