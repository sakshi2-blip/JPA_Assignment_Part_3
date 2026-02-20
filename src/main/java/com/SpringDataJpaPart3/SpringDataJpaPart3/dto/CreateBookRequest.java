package com.SpringDataJpaPart3.SpringDataJpaPart3.dto;

/**
 * Request DTO for creating/updating a Book.
 * FILE: CreateBookRequest.java
 * Used by BookController POST/PUT for Postman JSON body.
 */
public class CreateBookRequest {
	private String bookName;

	public String getBookName() { return bookName; }
	public void setBookName(String bookName) { this.bookName = bookName; }
}
