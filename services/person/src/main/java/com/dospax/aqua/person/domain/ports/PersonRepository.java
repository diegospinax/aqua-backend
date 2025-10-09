package com.dospax.aqua.person.domain.ports;

import com.dospax.aqua.person.domain.model.Person;
import com.dospax.aqua.person.domain.valueobject.PageRequest;
import com.dospax.aqua.person.domain.valueobject.PersonArea;
import com.dospax.aqua.person.domain.valueobject.PersonId;
import com.dospax.aqua.person.domain.valueobject.PersonTelephone;

import java.util.List;
import java.util.Optional;

public interface PersonRepository {
    Person save(Person person);

    Optional<Person> findById(PersonId personId);

    Optional<Person> findByTelephone(PersonTelephone telephone);

    List<Person> findAll(PageRequest pageRequest);

    List<Person> findByArea(PageRequest pageRequest, PersonArea area);

    void update(Person person);

    void delete(PersonId personId);
}
