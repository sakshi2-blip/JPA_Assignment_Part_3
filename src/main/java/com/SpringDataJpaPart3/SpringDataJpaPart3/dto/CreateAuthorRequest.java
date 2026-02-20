package com.SpringDataJpaPart3.SpringDataJpaPart3.dto;

import java.util.List;

public class CreateAuthorRequest {
	private String name;
	private AddressDTO address;
	private List<String> subjects;  // Q3 & Q4: at least 3 subjects

	public String getName() { return name; }
	public void setName(String name) { this.name = name; }
	public AddressDTO getAddress() { return address; }
	public void setAddress(AddressDTO address) { this.address = address; }
	public List<String> getSubjects() { return subjects; }
	public void setSubjects(List<String> subjects) { this.subjects = subjects; }
}
