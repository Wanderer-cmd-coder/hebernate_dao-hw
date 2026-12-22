package com.example.hibernate_dao.repository;

import com.example.hibernate_dao.person.PersonId;
import com.example.hibernate_dao.person.PersonTable;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.Collection;

@Repository
public class PersonRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public Collection<PersonTable> getPersonsByCity (String city) {
        return entityManager.createQuery(
                "SELECT p FROM PersonTable AS p WHERE p.cityOfLiving = :city",
                PersonTable.class
                )
                .setParameter("city", city)
                .getResultList();
    }



}
