package com.ibuildsoftware.stock.service;

import com.ibuildsoftware.stock.model.Person;
import com.ibuildsoftware.stock.repository.PersonRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PersonService {

    private final PersonRepository personRepository;

    public PersonService(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    public List<Person> findAll(Long companyId) {
        return personRepository.findAll(companyId);
    }

    public Optional<Person> findById(Long id, Long companyId) {
        return personRepository.findById(id, companyId);
    }

    public Optional<Person> findByIdentifierValue(String identifierValue) {
        return personRepository.findByIdentifierValue(identifierValue);
    }

    public Optional<Person> findByEmail(String email) {
        return personRepository.findByEmail(email);
    }

    public boolean existsByIdentifierValue(String identifierValue) {
        return personRepository.existsByIdentifierValue(identifierValue);
    }

    public boolean existsByIdentifierValueAndIdNot(String identifierValue, Long id) {
        return personRepository.existsByIdentifierValueAndIdNot(identifierValue, id);
    }

    public boolean existsByEmail(String email) {
        return personRepository.existsByEmail(email);
    }

    public boolean existsByEmailAndIdNot(String email, Long id) {
        return personRepository.existsByEmailAndIdNot(email, id);
    }

    public void deleteById(Long id, Long companyId) {
        personRepository.deleteById(id, companyId);
    }
}
