package com.dospax.aqua.person.domain.ports;

import com.dospax.aqua.person.domain.model.Person;
import com.dospax.aqua.person.domain.valueobject.PageValueObject;
import com.dospax.aqua.person.domain.valueobject.PersonArea;
import com.dospax.aqua.person.domain.valueobject.PersonId;
import com.dospax.aqua.person.domain.valueobject.PersonTelephone;

import com.dospax.aqua.person.domain.model.Page;
import java.util.Optional;

public interface PersonRepository {
    Person save(Person person);

    Optional<Person> findById(PersonId personId);

    Optional<Person> findByTelephone(PersonTelephone telephone);

    Page<Person> findAll(PageValueObject pageValueObject);

    Page<Person> findAllInactive(PageValueObject pageValueObject);

    Page<Person> findAllByArea(PageValueObject pageValueObject, PersonArea area);

    void update(Person person);

    void deactivate(PersonId personId);

    void activate(PersonId personId);

    boolean existsById(PersonId personId);
}
