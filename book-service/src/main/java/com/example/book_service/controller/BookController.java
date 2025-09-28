package com.example.book_service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.book_service.model.Book;
import com.example.book_service.repository.BookRepository;

@RestController
@RequestMapping("/books")
public class BookController {
	  private final BookRepository repo;
	  public BookController(BookRepository repo) { this.repo = repo; }

	  @GetMapping
	  public List<Book> all() { return repo.findAll(); }

	  @GetMapping("/student/{studentId}")
	  public List<Book> byStudent(@PathVariable Long studentId) {
	    return repo.findByStudentId(studentId);
	  }

	  @PostMapping
	  public Book create(@RequestBody Book book) { return repo.save(book); }

}
