package com.jlama.librarymanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.jlama.librarymanagement.entity.MBook;

public interface MBookRepository extends JpaRepository<MBook, Integer>, JpaSpecificationExecutor<MBook> {
	
	

}
