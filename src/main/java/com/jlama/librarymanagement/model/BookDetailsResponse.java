package com.jlama.librarymanagement.model;

import java.util.List;

import com.jlama.librarymanagement.entity.MBook;

public class BookDetailsResponse {

	private int id;
	
	private String bookName;
	
	private String author;
	
	private int numberOfCopy;
	
	private String description;
	
	private int genre;
	
	private List<BookDetails> bookDetails;
	
	public BookDetailsResponse(MBook book) {
		this.id = book.getId();
		this.bookName = book.getBookName();
		this.author = book.getAuthor();
		this.numberOfCopy = book.getNumberOfCopy();
		this.description = book.getDescription();
		this.genre = book.getGenre();
		this.bookDetails = book.getBookDetails().stream()
				.map(BookDetails::new)
				.toList();
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getBookName() {
		return bookName;
	}

	public void setBookName(String bookName) {
		this.bookName = bookName;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public int getNumberOfCopy() {
		return numberOfCopy;
	}

	public void setNumberOfCopy(int numberOfCopy) {
		this.numberOfCopy = numberOfCopy;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public int getGenre() {
		return genre;
	}

	public void setGenre(int genre) {
		this.genre = genre;
	}

	public List<BookDetails> getBookDetails() {
		return bookDetails;
	}

	public void setBookDetails(List<BookDetails> bookDetails) {
		this.bookDetails = bookDetails;
	}
	
}
