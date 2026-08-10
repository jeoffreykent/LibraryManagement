package com.jlama.librarymanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.jlama.librarymanagement.entity.MBorrower;

public interface MBorrowerRepository extends JpaRepository<MBorrower, Integer>, JpaSpecificationExecutor<MBorrower> {

}
