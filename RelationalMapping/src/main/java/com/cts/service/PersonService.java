package com.cts.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cts.dto.PersonRequestDTO;
import com.cts.dto.PersonResponseDTO;
import com.cts.model.Passport;
import com.cts.model.Person;
import com.cts.repository.PersonRepository;

import lombok.RequiredArgsConstructor;

@Service
public class PersonService {
	private final PersonRepository personRepository;
	
	public PersonService(PersonRepository personRepository) {
		super();
		this.personRepository = personRepository;
	}

	private PersonResponseDTO mapTODTO(Person person) {
		return new PersonResponseDTO(
				person.getPersonId(),
				person.getPersonName(),
				person.getEmail(),
				person.getPassport().getPassportNumber(),
				person.getPassport().getCountry()
			  );
	}
	
	public PersonResponseDTO savePerson(PersonRequestDTO dto) {
		Passport passport = new Passport();
		Person person = new Person();
		person.setPersonName(dto.getPersonName());
		person.setEmail(dto.getEmail());
		passport.setPassportNumber(dto.getPassportNumber());
		passport.setCountry(dto.getCountry());
		person.setPassport(passport);
		Person savedPerson = personRepository.save(person);
		return mapTODTO(savedPerson);
	}
	
	public PersonResponseDTO getPersonById(Integer id) {
		Person person = personRepository.findById(id).orElseThrow(()-> new RuntimeException("Person Not found"));
		return mapTODTO(person);
	}
	
	public List<PersonResponseDTO> getAllPersons(){
		return personRepository.findAll().stream().map(this::mapTODTO).toList();
	}
	
	public void deletePerson (Integer id) {
		personRepository.deleteById(id);
	}
}
