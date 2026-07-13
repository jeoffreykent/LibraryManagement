package com.jlama.librarymanagement.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "T_Book")
@Getter
@Setter
public class TBook {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	private int mBookDetailsId;
	
	private int borrowerId;
	
	private int dateBorrowed;
	
	private int dateReturned;
	
	private String remarks; // Additional information about the borrowing transaction, if needed.
	
	private int status;
	
	private int processedBy; // ID of the librarian who processed the transaction.
}
