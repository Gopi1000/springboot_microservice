package com.example.book_service.repository;



import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.book_service.model.Book;

public interface BookRepository extends JpaRepository<Book, Long>{
	 List<Book> findByStudentId(Long studentId);

}
