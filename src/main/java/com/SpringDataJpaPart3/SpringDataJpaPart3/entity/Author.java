package com.SpringDataJpaPart3.SpringDataJpaPart3.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;


@Entity
@Table(name = "authors")
public class Author {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String name;
	

	@Embedded
	private Address address;
	

	@ElementCollection(fetch = FetchType.LAZY)
	@CollectionTable(name = "author_subjects", joinColumns = @JoinColumn(name = "author_id"))
	@Column(name = "subject")
	private List<String> subjects = new ArrayList<>();
	

	@OneToOne(mappedBy = "author", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private Book oneToOneBook;
	

	@OneToMany(cascade = CascadeType.PERSIST, fetch = FetchType.LAZY)
	@JoinColumn(name = "author_id_unidirectional")
	private List<Book> oneToManyBooksUnidirectional = new ArrayList<>();
	

	@OneToMany(mappedBy = "authorBidirectional", cascade = CascadeType.PERSIST, fetch = FetchType.LAZY)
	private List<Book> oneToManyBooksBidirectional = new ArrayList<>();
	

	@ManyToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	@JoinTable(
		name = "author_books",
		joinColumns = @JoinColumn(name = "author_id"),
		inverseJoinColumns = @JoinColumn(name = "book_id")
	)
	private List<Book> manyToManyBooks = new ArrayList<>();
	

	public Author() {
	}
	
	public Author(String name, Address address) {
		this.name = name;
		this.address = address;
	}

	public void addSubject(String subject) {
		this.subjects.add(subject);
	}
	

	public void addOneToManyBookUnidirectional(Book book) {
		this.oneToManyBooksUnidirectional.add(book);
	}
	

	public void addOneToManyBookBidirectional(Book book) {
		this.oneToManyBooksBidirectional.add(book);
		book.setAuthor(this); // Set back reference
	}
	

	public void addManyToManyBook(Book book) {
		this.manyToManyBooks.add(book);
		book.getAuthors().add(this); // Set back reference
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
	
	public Address getAddress() {
		return address;
	}
	
	public void setAddress(Address address) {
		this.address = address;
	}
	
	public List<String> getSubjects() {
		return subjects;
	}
	
	public void setSubjects(List<String> subjects) {
		this.subjects = subjects;
	}
	
	public Book getOneToOneBook() {
		return oneToOneBook;
	}
	
	public void setOneToOneBook(Book oneToOneBook) {
		this.oneToOneBook = oneToOneBook;
		if (oneToOneBook != null) {
			oneToOneBook.setAuthor(this);
		}
	}
	
	public List<Book> getOneToManyBooksUnidirectional() {
		return oneToManyBooksUnidirectional;
	}
	
	public void setOneToManyBooksUnidirectional(List<Book> oneToManyBooksUnidirectional) {
		this.oneToManyBooksUnidirectional = oneToManyBooksUnidirectional;
	}
	
	public List<Book> getOneToManyBooksBidirectional() {
		return oneToManyBooksBidirectional;
	}
	
	public void setOneToManyBooksBidirectional(List<Book> oneToManyBooksBidirectional) {
		this.oneToManyBooksBidirectional = oneToManyBooksBidirectional;
	}
	
	public List<Book> getManyToManyBooks() {
		return manyToManyBooks;
	}
	
	public void setManyToManyBooks(List<Book> manyToManyBooks) {
		this.manyToManyBooks = manyToManyBooks;
	}
	
	@Override
	public String toString() {
		return "Author [id=" + id + ", name=" + name + ", address=" + address + ", subjects=" + subjects + "]";
	}
}
