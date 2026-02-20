package com.SpringDataJpaPart3.SpringDataJpaPart3.dto;

/**
 * DTO for Address (embedded in Author).
 * Used in REST request/response to avoid exposing entities directly.
 */
public class AddressDTO {
	private String streetNumber;
	private String location;
	private String state;

	public AddressDTO() {}

	public AddressDTO(String streetNumber, String location, String state) {
		this.streetNumber = streetNumber;
		this.location = location;
		this.state = state;
	}

	public String getStreetNumber() { return streetNumber; }
	public void setStreetNumber(String streetNumber) { this.streetNumber = streetNumber; }
	public String getLocation() { return location; }
	public void setLocation(String location) { this.location = location; }
	public String getState() { return state; }
	public void setState(String state) { this.state = state; }
}
