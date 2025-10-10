package com.dospax.aqua.person.domain.ports;

import com.dospax.aqua.person.domain.model.Person;
import com.dospax.aqua.person.domain.valueobject.PageableRequest;
import com.dospax.aqua.person.domain.valueobject.PersonArea;
import com.dospax.aqua.person.domain.valueobject.PersonId;
import com.dospax.aqua.person.domain.valueobject.PersonTelephone;

import com.dospax.aqua.person.domain.model.Page;
import java.util.Optional;

public interface PersonRepository {
    Person save(Person person);

    Optional<Person> findById(PersonId personId);

    Optional<Person> findByTelephone(PersonTelephone telephone);

    Page<Person> findAll(PageableRequest pageableRequest);

    Page<Person> findByArea(PageableRequest pageableRequest, PersonArea area);

    void update(Person person);

    void delete(PersonId personId);
}
