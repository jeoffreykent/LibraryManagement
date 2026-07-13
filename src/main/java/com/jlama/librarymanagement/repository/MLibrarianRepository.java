package com.jlama.librarymanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jlama.librarymanagement.entity.MLibrarian;

public interface MLibrarianRepository extends JpaRepository<MLibrarian, Integer> {

}
