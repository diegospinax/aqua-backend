package com.dospax.aqua.person.application.usecase;

import com.dospax.aqua.person.domain.model.Person;
import com.dospax.aqua.person.domain.valueobject.PageRequest;
import com.dospax.aqua.person.domain.valueobject.PersonArea;
import com.dospax.aqua.person.domain.valueobject.PersonId;

import java.util.List;

public interface FindUseCase {
    Person findById(PersonId personId);

    List<Person> findAll(PageRequest pageRequest);

    List<Person> findByArea(PageRequest pageRequest, PersonArea area);
}
