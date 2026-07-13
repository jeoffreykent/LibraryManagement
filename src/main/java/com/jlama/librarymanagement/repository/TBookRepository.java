package com.jlama.librarymanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jlama.librarymanagement.entity.TBook;

public interface TBookRepository extends JpaRepository<TBook, Integer> {

}
