package com.jlama.librarymanagement.model;

public class Borrower {
	private int id;
	
	private String name;
	
	private String address;
	
	private long idNo;

	public Borrower(int id, String name, String address, long idNo) {
		this.id = id;
		this.name = name;
		this.address = address;
		this.idNo = idNo;
	}
	
	public Borrower() {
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
