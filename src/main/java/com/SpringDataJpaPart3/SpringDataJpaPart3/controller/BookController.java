package com.SpringDataJpaPart3.SpringDataJpaPart3.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.SpringDataJpaPart3.SpringDataJpaPart3.dto.CreateBookRequest;
import com.SpringDataJpaPart3.SpringDataJpaPart3.entity.Book;
import com.SpringDataJpaPart3.SpringDataJpaPart3.service.BookService;


@RestController
@RequestMapping("/api/books")
public class BookController {

	@Autowired
	private BookService bookService;

	@GetMapping
	public ResponseEntity<List<Book>> getAll() {
		return ResponseEntity.ok(bookService.findAll());
	}

	@GetMapping("/{id}")
	public ResponseEntity<Book> getById(@PathVariable Long id) {
		Book b = bookService.findById(id);
		if (b == null) return ResponseEntity.notFound().build();
		return ResponseEntity.ok(b);
	}


	@PostMapping
	public ResponseEntity<Book> create(@RequestBody CreateBookRequest request) {
		Book book = new Book(request.getBookName());
		Book created = bookService.save(book);
		return ResponseEntity.status(HttpStatus.CREATED).body(created);
	}


	@PutMapping("/{id}")
	public ResponseEntity<Book> update(@PathVariable Long id, @RequestBody CreateBookRequest request) {
		Book existing = bookService.findById(id);
		if (existing == null) return ResponseEntity.notFound().build();
		existing.setBookName(request.getBookName());
		return ResponseEntity.ok(bookService.save(existing));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {
		bookService.deleteById(id);
		return ResponseEntity.noContent().build();
	}
}
