package com.SpringDataJpaPart3.SpringDataJpaPart3.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.SpringDataJpaPart3.SpringDataJpaPart3.entity.Book;
import com.SpringDataJpaPart3.SpringDataJpaPart3.repository.BookRepository;

@Service
@Transactional
public class BookService {

	@Autowired
	private BookRepository bookRepository;

	public Book save(Book book) {
		return bookRepository.save(book);
	}

	public List<Book> findAll() {
		return bookRepository.findAll();
	}

	public Book findById(Long id) {
		return bookRepository.findById(id).orElse(null);
	}

	public void deleteById(Long id) {
		bookRepository.deleteById(id);
	}
}
