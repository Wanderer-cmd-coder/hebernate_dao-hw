package com.example.hibernate_dao.controller;

import com.example.hibernate_dao.person.PersonTable;
import com.example.hibernate_dao.repository.PersonRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;

import static tools.jackson.databind.type.LogicalType.Collection;

@RestController
@RequestMapping("/persons")
public class PersonController {

    private final PersonRepository personRepository;

    public PersonController(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    @GetMapping("/by-city")
    public Collection<PersonTable> findByCity (@RequestParam String city) {
        return personRepository.getPersonsByCity(city);
    }
}
