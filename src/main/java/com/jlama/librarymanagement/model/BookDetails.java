package com.jlama.librarymanagement.model;

import com.jlama.librarymanagement.entity.MBookDetails;

public class BookDetails {

	private int id;

	private long serialNumber;
	
	private int status;
	
	private String remarks;

	public BookDetails(MBookDetails bookDetails) {
		this.id = bookDetails.getId();
		this.serialNumber = bookDetails.getSerialNumber();
		this.status = bookDetails.getStatus();
		this.remarks = bookDetails.getRemarks();
	}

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
	
}
