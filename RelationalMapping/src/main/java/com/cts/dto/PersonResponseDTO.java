package com.cts.dto;



public class PersonResponseDTO {
	Integer personID;
	String personName;
	String email;
	Long passportNumber;
	String country;
	public PersonResponseDTO(Integer personID, String personName, String email, Long passportNumber, String country) {
		super();
		this.personID = personID;
		this.personName = personName;
		this.email = email;
		this.passportNumber = passportNumber;
		this.country = country;
	}
}
