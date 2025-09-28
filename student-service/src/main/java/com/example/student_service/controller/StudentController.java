package com.example.student_service.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.example.student_service.model.Student;
import com.example.student_service.repository.StudentRepository;
import com.example.student_service.dto.BookDTO;
import com.example.student_service.dto.StudentResponse;
import com.example.student_service.client.BookClient;

@RestController
@RequestMapping("/students")
public class StudentController {

	private final StudentRepository repo;
	private final BookClient bookClient;

	public StudentController(StudentRepository repo, BookClient bookClient) {
		this.repo = repo;
		this.bookClient = bookClient;
	}

	@GetMapping
	public List<Student> all() {
		return repo.findAll();
	}

	@GetMapping("/{id}")
	public StudentResponse getWithBooks(@PathVariable Long id) {
		Student s = repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
		List<BookDTO> books = bookClient.getBooksByStudentId(id); // Feign call
		return new StudentResponse(s.getId(), s.getName(), s.getAge(), books);
	}

	@PostMapping
	public Student create(@RequestBody Student student) {
		return repo.save(student);
	}

}
