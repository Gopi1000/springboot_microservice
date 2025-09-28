package com.example.student_service.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.student_service.dto.BookDTO;

@FeignClient(name = "book-service")
public interface BookClient {

	@GetMapping("/books/student/{studentId}")
	List<BookDTO> getBooksByStudentId(@PathVariable("studentId") Long studentId);

}
