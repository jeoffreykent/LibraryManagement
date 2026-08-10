package com.jlama.librarymanagement.entity;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "M_Book")
public class MBook {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "m_book_id_seq")
	@SequenceGenerator(name = "m_book_id_seq", sequenceName = "m_book_id_seq", allocationSize = 1)
	private int id;
	
	@Column(name = "bookname")
	private String bookName;
	
	private String author;
	
	@Column(name = "numberofcopy")
	private int numberOfCopy;
	
	private String description;
	
	private int genre;
	
	@OneToMany(mappedBy = "mBook", fetch = FetchType.EAGER) // Assuming MBookDetails has a field named 'mBook' for the relationship
	private List<MBookDetails> bookDetails; // One-to-many relationship with MBookDetails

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

	public List<MBookDetails> getBookDetails() {
		return bookDetails;
	}

	public void setBookDetails(List<MBookDetails> bookDetails) {
		this.bookDetails = bookDetails;
	}
}
