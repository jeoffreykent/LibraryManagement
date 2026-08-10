package com.jlama.librarymanagement.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "M_Borrower")
public class MBorrower {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "m_borrower_id_seq")
	@SequenceGenerator(name = "m_borrower_id_seq", sequenceName = "m_borrower_id_seq", allocationSize = 1)
	private int id;
	
	private String name;
	
	private String address;
	
	@Column(name = "idno")
	private long idNo;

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
