package com.SpringDataJpaPart3.SpringDataJpaPart3.demo;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.SpringDataJpaPart3.SpringDataJpaPart3.entity.Address;
import com.SpringDataJpaPart3.SpringDataJpaPart3.entity.Author;
import com.SpringDataJpaPart3.SpringDataJpaPart3.entity.Book;
import com.SpringDataJpaPart3.SpringDataJpaPart3.repository.AuthorRepository;
import com.SpringDataJpaPart3.SpringDataJpaPart3.repository.BookRepository;
import com.SpringDataJpaPart3.SpringDataJpaPart3.service.AuthorService;

@Component
public class JpaRelationshipsDemo implements CommandLineRunner {
	
	@Autowired
	private AuthorService authorService;
	
	@Autowired
	private AuthorRepository authorRepository;
	
	@Autowired
	private BookRepository bookRepository;
	
	@Override
	@Transactional
	public void run(String... args) throws Exception {
		System.out.println("=== Starting JPA Relationships Demo ===");
		
		// Q1 & Q2
		Address address1 = new Address("123", "Main Street", "California");
		Address address2 = new Address("456", "Oak Avenue", "New York");
		Address address3 = new Address("789", "Park Road", "Texas");
		
		// Q3 & Q4
		Author author1 = new Author("John Doe", address1);
		author1.addSubject("Mathematics");
		author1.addSubject("Physics");
		author1.addSubject("Computer Science");
		
		Author author2 = new Author("Jane Smith", address2);
		author2.addSubject("Literature");
		author2.addSubject("History");
		author2.addSubject("Philosophy");
		
		Author author3 = new Author("Bob Johnson", address3);
		author3.addSubject("Chemistry");
		author3.addSubject("Biology");
		author3.addSubject("Medicine");
		
		// Save authors
		author1 = authorService.saveAuthor(author1);
		author2 = authorService.saveAuthor(author2);
		author3 = authorService.saveAuthor(author3);
		
		System.out.println("Saved Authors with Addresses and Subjects:");
		System.out.println("Author1: " + author1);
		System.out.println("Author2: " + author2);
		System.out.println("Author3: " + author3);
		
		// Q5 & Q6
		System.out.println("\n=== Q6: One-to-One Relationship ===");
		Book book1 = new Book("Introduction to Java");
		book1.setAuthor(author1);
		author1.setOneToOneBook(book1);
		bookRepository.save(book1);
		System.out.println("One-to-One: Author1 -> Book1");
		
		// Q7
		System.out.println("\n=== Q7: One-to-Many Unidirectional ===");
		Book book2 = new Book("Advanced Java Programming");
		Book book3 = new Book("Java Design Patterns");
		author1.addOneToManyBookUnidirectional(book2);
		author1.addOneToManyBookUnidirectional(book3);
		authorRepository.save(author1); // Cascade save will save books
		System.out.println("One-to-Many Unidirectional: Author1 -> [Book2, Book3]");
		
		// Q7
		System.out.println("\n=== Q7: One-to-Many Bidirectional ===");
		Book book4 = new Book("Spring Framework Guide");
		Book book5 = new Book("Hibernate Tutorial");
		author2.addOneToManyBookBidirectional(book4);
		author2.addOneToManyBookBidirectional(book5);
		authorRepository.save(author2); // Cascade save will save books
		System.out.println("One-to-Many Bidirectional: Author2 -> [Book4, Book5]");
		
		// Q8
		System.out.println("\n=== Q8: Many-to-Many Relationship ===");
		Book book6 = new Book("Database Design");
		Book book7 = new Book("SQL Mastery");
		bookRepository.save(book6);
		bookRepository.save(book7);
		
		author1.addManyToManyBook(book6);
		author1.addManyToManyBook(book7);
		author2.addManyToManyBook(book6);
		author3.addManyToManyBook(book7);
		
		authorRepository.save(author1);
		authorRepository.save(author2);
		authorRepository.save(author3);
		

	}
}
