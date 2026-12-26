package com.example.hibernate_dao.controller;

import com.example.hibernate_dao.person.PersonTable;
import com.example.hibernate_dao.repository.PersonRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/persons")
public class PersonController {

    private final PersonRepository personRepository;

    public PersonController(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    @GetMapping("/by-city")
    public List<PersonTable> findByCity(@RequestParam String city) {
        return personRepository.findByCityOfLiving(city);
    }

    @GetMapping("/by-age")
    public List<PersonTable> findByAge(@RequestParam int age) {
        return personRepository.findByIdAgeLessThanOrderByIdAgeAsc(age);
    }

    @GetMapping("/by-name-surname")
    public ResponseEntity<PersonTable> findByNameAndSurname(@RequestParam String name, @RequestParam String surname) {
        return ResponseEntity.of(personRepository.findByIdNameAndIdSurname(name, surname)
        );
    }
}
