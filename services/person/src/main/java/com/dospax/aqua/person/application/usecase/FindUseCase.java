package com.dospax.aqua.person.application.usecase;

import com.dospax.aqua.person.domain.model.Page;
import com.dospax.aqua.person.domain.model.Person;
import com.dospax.aqua.person.domain.valueobject.PageableRequest;
import com.dospax.aqua.person.domain.valueobject.PersonArea;
import com.dospax.aqua.person.domain.valueobject.PersonId;

public interface FindUseCase {
    Person findById(PersonId personId);

    Page<Person> findAll(PageableRequest pageableRequest);

    Page<Person> findByArea(PageableRequest pageableRequest, PersonArea area);
}
