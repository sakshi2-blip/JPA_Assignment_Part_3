package com.SpringDataJpaPart3.SpringDataJpaPart3.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.SpringDataJpaPart3.SpringDataJpaPart3.dto.AddressDTO;
import com.SpringDataJpaPart3.SpringDataJpaPart3.dto.CreateAuthorRequest;
import com.SpringDataJpaPart3.SpringDataJpaPart3.entity.Address;
import com.SpringDataJpaPart3.SpringDataJpaPart3.entity.Author;
import com.SpringDataJpaPart3.SpringDataJpaPart3.entity.Book;
import com.SpringDataJpaPart3.SpringDataJpaPart3.repository.AuthorRepository;


@Service
@Transactional
public class AuthorService {
	
	@Autowired
	private AuthorRepository authorRepository;
	@Autowired
	private BookService bookService;

	public Author saveAuthor(Author author) {
		return authorRepository.save(author);
	}
	

	public Author createAuthorWithRelationships(String name, Address address, List<String> subjects) {
		Author author = new Author(name, address);
		
		// Q4: Add 3 subjects for the author
		if (subjects != null && subjects.size() >= 3) {
			author.addSubject(subjects.get(0));
			author.addSubject(subjects.get(1));
			author.addSubject(subjects.get(2));
		}
		
		return authorRepository.save(author);
	}
	

	public List<Author> findAllAuthors() {
		return authorRepository.findAll();
	}
	

	public Author findAuthorById(Long id) {
		return authorRepository.findById(id).orElse(null);
	}


	public Author findAuthorByIdWithRelations(Long id) {
		Author a = authorRepository.findById(id).orElse(null);
		if (a == null) return null;
		// Trigger lazy loads inside transaction
		if (a.getSubjects() != null) a.getSubjects().size();
		if (a.getOneToOneBook() != null) a.getOneToOneBook().getBookName();
		if (a.getOneToManyBooksUnidirectional() != null) a.getOneToManyBooksUnidirectional().size();
		if (a.getOneToManyBooksBidirectional() != null) a.getOneToManyBooksBidirectional().size();
		if (a.getManyToManyBooks() != null) a.getManyToManyBooks().size();
		return a;
	}

	public Author createFromRequest(CreateAuthorRequest req) {
		Address addr = null;
		if (req.getAddress() != null) {
			AddressDTO dto = req.getAddress();
			addr = new Address(dto.getStreetNumber(), dto.getLocation(), dto.getState());
		}
		Author author = new Author(req.getName(), addr);
		if (req.getSubjects() != null) {
			for (String s : req.getSubjects()) author.addSubject(s);
		}
		return authorRepository.save(author);
	}


	public Author updateFromRequest(Long id, CreateAuthorRequest req) {
		Author author = authorRepository.findById(id).orElse(null);
		if (author == null) return null;
		if (req.getName() != null) author.setName(req.getName());
		if (req.getAddress() != null) {
			AddressDTO dto = req.getAddress();
			author.setAddress(new Address(dto.getStreetNumber(), dto.getLocation(), dto.getState()));
		}
		if (req.getSubjects() != null) {
			author.getSubjects().clear();
			for (String s : req.getSubjects()) author.addSubject(s);
		}
		return authorRepository.save(author);
	}

	public void deleteById(Long id) {
		authorRepository.deleteById(id);
	}



	public Author linkOneToOneBook(Long authorId, Long bookId) {
		Author author = authorRepository.findById(authorId).orElse(null);
		Book book = bookService.findById(bookId);
		if (author == null || book == null) return null;
		author.setOneToOneBook(book);
		book.setAuthor(author);
		bookService.save(book);
		return authorRepository.save(author);
	}

	public Author addOneToManyBooksUnidirectional(Long authorId, List<Long> bookIds) {
		Author author = authorRepository.findById(authorId).orElse(null);
		if (author == null) return null;
		for (Long bid : bookIds) {
			Book b = bookService.findById(bid);
			if (b != null) author.addOneToManyBookUnidirectional(b);
		}
		return authorRepository.save(author);
	}

	public Author addOneToManyBooksBidirectional(Long authorId, List<Long> bookIds) {
		Author author = authorRepository.findById(authorId).orElse(null);
		if (author == null) return null;
		for (Long bid : bookIds) {
			Book b = bookService.findById(bid);
			if (b != null) author.addOneToManyBookBidirectional(b);
		}
		return authorRepository.save(author);
	}

	public Author addManyToManyBooks(Long authorId, List<Long> bookIds) {
		Author author = authorRepository.findById(authorId).orElse(null);
		if (author == null) return null;
		for (Long bid : bookIds) {
			Book b = bookService.findById(bid);
			if (b != null) author.addManyToManyBook(b);
		}
		return authorRepository.save(author);
	}
}
