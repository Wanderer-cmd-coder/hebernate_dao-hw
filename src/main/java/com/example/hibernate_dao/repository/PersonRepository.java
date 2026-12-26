package com.example.hibernate_dao.repository;

import com.example.hibernate_dao.person.PersonId;
import com.example.hibernate_dao.person.PersonTable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PersonRepository extends JpaRepository<PersonTable, PersonId> {

List<PersonTable> findByCityOfLiving(String cityOfLiving);

List<PersonTable> findByIdAgeLessThanOrderByIdAgeAsc(int age);

Optional<PersonTable> findByIdNameAndIdSurname(String name, String surname);

}
