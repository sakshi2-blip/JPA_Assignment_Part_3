package com.SpringDataJpaPart3.SpringDataJpaPart3.entity;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

/**
 * Q5, Q6, Q7, Q8: Book Entity with various relationships to Author
 * 
 * FILE: Book.java
 * 
 * WHY THIS APPROACH:
 * 
 * Q5 - Book Entity:
 * - Simple @Entity with @Id and bookName field
 * - Uses @GeneratedValue for auto-increment primary key
 * 
 * Q6 - One-to-One:
 * - @OneToOne with @JoinColumn creates foreign key 'author_id' in books table
 * - Book owns the relationship (has the foreign key)
 * - CascadeType.ALL ensures operations cascade to Author
 * 
 * Q7 - One-to-Many Bidirectional:
 * - @ManyToOne creates the back reference to Author
 * - @JoinColumn specifies the foreign key column name
 * - This is the "owning" side of the bidirectional relationship
 * 
 * Q8 - Many-to-Many:
 * - @ManyToMany with mappedBy indicates Author owns the relationship
 * - Join table is defined in Author entity
 * - Both sides can navigate to each other
 * 
 * ALTERNATIVE APPROACHES:
 * 
 * For One-to-One:
 * - Could put foreign key on Author side (author would have book_id)
 * - Could use @OneToOne without @JoinColumn (creates separate join table - not recommended)
 * 
 * For One-to-Many Bidirectional:
 * - Could make Author the owning side (but foreign key must be in Book table)
 * - Could use unidirectional only (remove @ManyToOne from Book)
 * 
 * For Many-to-Many:
 * - Could define @JoinTable here instead of Author (either side can own)
 * - Could create explicit intermediate entity for additional columns (e.g., publication_date)
 */
@Entity
@Table(name = "books")
public class Book {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	/**
	 * Q5: Book Name instance variable
	 */
	@Column(name = "book_name")
	private String bookName;
	
	/**
	 * Q6: One-to-One Relationship with Author
	 * - This side owns the relationship (has foreign key)
	 * - Creates 'author_id' column in books table
	 * - CascadeType.ALL: operations cascade to Author
	 */
	@OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	@JoinColumn(name = "author_id")
	@JsonIgnore  // Avoid circular serialization when returning Author with books in Postman
	private Author author;
	
	/**
	 * Q7: Many-to-One Relationship (Bidirectional One-to-Many)
	 * - This is the "owning" side of the bidirectional relationship
	 * - Creates 'author_id_bidirectional' column in books table
	 * - Author has @OneToMany with mappedBy="authorBidirectional" pointing to this field
	 * - Note: Unidirectional One-to-Many doesn't have a field in Book (only in Author)
	 */
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "author_id_bidirectional")
	@JsonIgnore
	private Author authorBidirectional;
	
	/**
	 * Q8: Many-to-Many Relationship with Author
	 * - mappedBy indicates Author owns the relationship
	 * - Join table is defined in Author entity
	 * - Both sides can navigate to each other
	 */
	@ManyToMany(mappedBy = "manyToManyBooks", fetch = FetchType.LAZY)
	@JsonIgnore
	private List<Author> authors = new ArrayList<>();
	
	// Constructors
	public Book() {
	}
	
	public Book(String bookName) {
		this.bookName = bookName;
	}
	
	// Getters and Setters
	public Long getId() {
		return id;
	}
	
	public void setId(Long id) {
		this.id = id;
	}
	
	public String getBookName() {
		return bookName;
	}
	
	public void setBookName(String bookName) {
		this.bookName = bookName;
	}
	
	public Author getAuthor() {
		return author;
	}
	
	public void setAuthor(Author author) {
		this.author = author;
	}
	
	public Author getAuthorBidirectional() {
		return authorBidirectional;
	}
	
	public void setAuthorBidirectional(Author authorBidirectional) {
		this.authorBidirectional = authorBidirectional;
	}
	
	public List<Author> getAuthors() {
		return authors;
	}
	
	public void setAuthors(List<Author> authors) {
		this.authors = authors;
	}
	
	@Override
	public String toString() {
		return "Book [id=" + id + ", bookName=" + bookName + "]";
	}
}
