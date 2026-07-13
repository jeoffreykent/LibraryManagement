package com.jlama.librarymanagement.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "M_Bookdetails")
public class MBookDetails {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@Column(name = "serialnumber")
	private long serialNumber;
	
	private int status; // 0 for available, 1 for loaned, 2 for reserved, etc.
	
	private String remarks; // Additional information about the book copy, if needed.
	
	@ManyToOne
	@JoinColumn(name = "mbookid") // Foreign key to MBook
	private MBook mBook;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public long getSerialNumber() {
		return serialNumber;
	}

	public void setSerialNumber(long serialNumber) {
		this.serialNumber = serialNumber;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public MBook getmBook() {
		return mBook;
	}

	public void setmBook(MBook mBook) {
		this.mBook = mBook;
	}
	
}
