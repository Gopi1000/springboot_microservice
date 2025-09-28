package com.example.student_service.dto;

import java.util.List;

public class StudentResponse {

	private Long id;
	private String name;
	private Integer age;
	private List<BookDTO> books;

	public StudentResponse(Long id, String name, Integer age, List<BookDTO> books) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
		this.books = books;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Integer getAge() {
		return age;
	}

	public void setAge(Integer age) {
		this.age = age;
	}

	public List<BookDTO> getBooks() {
		return books;
	}

	public void setBooks(List<BookDTO> books) {
		this.books = books;
	}

}
