package com.jlama.librarymanagement.service;

import java.util.List;

import org.springframework.data.jpa.domain.Specification;

import com.jlama.librarymanagement.constant.Message;
import com.jlama.librarymanagement.constant.ResponseStatus;
import com.jlama.librarymanagement.entity.MBorrower;
import com.jlama.librarymanagement.model.Borrower;
import com.jlama.librarymanagement.model.BorrowerResponse;
import com.jlama.librarymanagement.model.Response;
import com.jlama.librarymanagement.repository.MBorrowerRepository;

public class BorrowerService {
	
	private MBorrowerRepository mBorrowerRepository;
	
	public BorrowerService(MBorrowerRepository mBorrowerRepository) {
		this.mBorrowerRepository = mBorrowerRepository;
	}
	
	//Search borrower 
	public List<BorrowerResponse> getBorrowers(Borrower borrower){
		
		Specification<MBorrower> spec = (root, query, cb) -> cb.conjunction();
		
		if(borrower.getName() != null) {
			spec = spec.and((root, query, criteriaBuilder) -> 
			criteriaBuilder.like(root.get("name"), "%" + borrower.getName() + "%")); 
		}
		
		if(borrower.getId() != 0) {
			spec = spec.and((root, query, criteriaBuilder) ->
			criteriaBuilder.equal(root.get("idNo"), borrower.getIdNo())); 
		}
		
		List<MBorrower> mBorrowers = mBorrowerRepository.findAll(spec);
		
		List<BorrowerResponse> borrowersResponses = mBorrowers.stream()
				.map(BorrowerResponse::new)
				.toList();
		
		return borrowersResponses;
	}
	
	//Update borrower details
	public Response updateBorrower(Borrower borrower) {
		MBorrower entity = mBorrowerRepository.findById(borrower.getId())
				.orElseThrow(() -> new RuntimeException("Borrower not found with id: " + borrower.getId()));
		
		entity.setName(borrower.getName());
		entity.setAddress(borrower.getAddress());
		entity.setIdNo(borrower.getIdNo());
		
		mBorrowerRepository.save(entity);
		
		Response response = new Response(Message.UPDATE_BORROWER_SUCCESS.getValue(), 
				ResponseStatus.SUCCESS.getValue(), 
				ResponseStatus.SUCCESS.getCode(), 
				null);
		
		return response;
	}
	
	
	
	//Create new borrower record
	public Response createBorrower(Borrower borrower) {
		MBorrower entity = new MBorrower();
		entity.setName(borrower.getName());
		entity.setAddress(borrower.getAddress());
		entity.setIdNo(borrower.getIdNo());
		
		mBorrowerRepository.save(entity);
		
		Response response = new Response(Message.BORROW_BOOK_SUCCESS.getValue(), 
				ResponseStatus.SUCCESS.getValue(), 
				ResponseStatus.SUCCESS.getCode(), 
				null);
		
		return response;
	}
	
}
