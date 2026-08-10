package com.jlama.librarymanagement.service;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.jpa.domain.Specification;

import com.jlama.librarymanagement.entity.MBorrower;
import com.jlama.librarymanagement.model.Borrower;
import com.jlama.librarymanagement.model.BorrowerResponse;
import com.jlama.librarymanagement.model.Response;
import com.jlama.librarymanagement.repository.MBorrowerRepository;

@ExtendWith(MockitoExtension.class)
public class BorrowerServiceTest {

	@Mock
	private MBorrowerRepository mBorrowerRepository;
	
	@InjectMocks
	private BorrowerService borrowerService;
	
	@Test
	void testGetBorrowersByIdNo() {
		List<MBorrower> mBorrowers = new ArrayList<MBorrower>();
		MBorrower mBorrower = new MBorrower();
		
		mBorrower.setId(0);
		mBorrower.setName("John Doe");
		mBorrower.setAddress("123 Main St");
		mBorrower.setIdNo(123456789);
		
		mBorrowers.add(mBorrower);
		
		when(mBorrowerRepository.findAll(any(Specification.class))).thenReturn(mBorrowers);
		
		Borrower borrower = new Borrower();
		borrower.setIdNo(123456789);
		
		List<BorrowerResponse> response = borrowerService.getBorrowers(borrower);
		
		assertNotNull(response);
	}
	
	@Test
	void testGetBorrowersByName() {
		List<MBorrower> mBorrowers = new ArrayList<MBorrower>();
		MBorrower mBorrower = new MBorrower();
		
		mBorrower.setId(0);
		mBorrower.setName("John Doe");
		mBorrower.setAddress("123 Main St");
		mBorrower.setIdNo(123456789);
		
		mBorrowers.add(mBorrower);
		
		when(mBorrowerRepository.findAll(any(Specification.class))).thenReturn(mBorrowers);
		
		Borrower borrower = new Borrower();
		borrower.setName("John Doe");
		
		List<BorrowerResponse> response = borrowerService.getBorrowers(borrower);
		
		assertNotNull(response);
	}
	
	@Test
	void testUpdateBorrower() {
		Borrower borrower = new Borrower();
		borrower.setId(1);
		borrower.setName("John Qwe");
		borrower.setAddress("123456 Main St");
		borrower.setIdNo(111111111);
		
		MBorrower mBorrower = new MBorrower();
		mBorrower.setId(1);
		mBorrower.setName("John Doe");
		mBorrower.setAddress("123 Main St");
		mBorrower.setIdNo(123456789);
		
		when(mBorrowerRepository.findById(borrower.getId())).thenReturn(Optional.of(mBorrower));
		
		when(mBorrowerRepository.save(any(MBorrower.class))).thenReturn(mBorrower);
		
		Response response = borrowerService.updateBorrower(borrower);
		
		assertNotNull(response);
	}	
	
	@Test
	void testCreateBorrower() {
		Borrower borrower = new Borrower();
		borrower.setName("John Doe");
		borrower.setAddress("123 Main St");
		borrower.setIdNo(123456789);
		
		MBorrower mBorrower = new MBorrower();
		mBorrower.setId(1);
		mBorrower.setName("John Doe");
		mBorrower.setAddress("123 Main St");
		mBorrower.setIdNo(123456789);
		
		when(mBorrowerRepository.save(any(MBorrower.class))).thenReturn(mBorrower);
		
		Response response = borrowerService.createBorrower(borrower);
		
		assertNotNull(response);
	}
}
