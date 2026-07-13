package com.jlama.librarymanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jlama.librarymanagement.entity.MBorrower;

public interface MBorrowerRepository extends JpaRepository<MBorrower, Integer> {

}
