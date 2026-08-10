package com.jlama.librarymanagement.model;

import com.jlama.librarymanagement.entity.MBorrower;

public class BorrowerResponse {
	
	private int id;

	private String name;
	
	private String address;
	
	private long idNo;

	public BorrowerResponse(MBorrower borrower) {
		this.id = borrower.getId();
		this.name = borrower.getName();
		this.address = borrower.getAddress();
		this.idNo = borrower.getIdNo();
	}
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public long getIdNo() {
		return idNo;
	}

	public void setIdNo(long idNo) {
		this.idNo = idNo;
	}
	
	
}
