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

import com.SpringDataJpaPart3.SpringDataJpaPart3.dto.CreateAuthorRequest;
import com.SpringDataJpaPart3.SpringDataJpaPart3.entity.Author;
import com.SpringDataJpaPart3.SpringDataJpaPart3.service.AuthorService;

@RestController
@RequestMapping("/api/authors")
public class AuthorController {

	@Autowired
	private AuthorService authorService;



	@GetMapping
	public ResponseEntity<List<Author>> getAll() {
		return ResponseEntity.ok(authorService.findAllAuthors());
	}


	@GetMapping("/{id}")
	public ResponseEntity<Author> getById(@PathVariable Long id) {
		Author a = authorService.findAuthorByIdWithRelations(id);
		if (a == null) return ResponseEntity.notFound().build();
		return ResponseEntity.ok(a);
	}

	@PostMapping
	public ResponseEntity<Author> create(@RequestBody CreateAuthorRequest request) {
		Author created = authorService.createFromRequest(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(created);
	}


	@PutMapping("/{id}")
	public ResponseEntity<Author> update(@PathVariable Long id, @RequestBody CreateAuthorRequest request) {
		Author updated = authorService.updateFromRequest(id, request);
		if (updated == null) return ResponseEntity.notFound().build();
		return ResponseEntity.ok(updated);
	}


	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {
		authorService.deleteById(id);
		return ResponseEntity.noContent().build();
	}


	@PostMapping("/{authorId}/one-to-one/book/{bookId}")
	public ResponseEntity<Author> linkOneToOneBook(@PathVariable Long authorId, @PathVariable Long bookId) {
		Author a = authorService.linkOneToOneBook(authorId, bookId);
		if (a == null) return ResponseEntity.notFound().build();
		return ResponseEntity.ok(authorService.findAuthorByIdWithRelations(authorId));
	}


	@PostMapping("/{authorId}/one-to-many-unidirectional")
	public ResponseEntity<Author> addOneToManyUnidirectional(@PathVariable Long authorId, @RequestBody List<Long> bookIds) {
		Author a = authorService.addOneToManyBooksUnidirectional(authorId, bookIds);
		if (a == null) return ResponseEntity.notFound().build();
		return ResponseEntity.ok(authorService.findAuthorByIdWithRelations(authorId));
	}


	@PostMapping("/{authorId}/one-to-many-bidirectional")
	public ResponseEntity<Author> addOneToManyBidirectional(@PathVariable Long authorId, @RequestBody List<Long> bookIds) {
		Author a = authorService.addOneToManyBooksBidirectional(authorId, bookIds);
		if (a == null) return ResponseEntity.notFound().build();
		return ResponseEntity.ok(authorService.findAuthorByIdWithRelations(authorId));
	}


	@PostMapping("/{authorId}/many-to-many/books")
	public ResponseEntity<Author> addManyToManyBooks(@PathVariable Long authorId, @RequestBody List<Long> bookIds) {
		Author a = authorService.addManyToManyBooks(authorId, bookIds);
		if (a == null) return ResponseEntity.notFound().build();
		return ResponseEntity.ok(authorService.findAuthorByIdWithRelations(authorId));
	}
}
