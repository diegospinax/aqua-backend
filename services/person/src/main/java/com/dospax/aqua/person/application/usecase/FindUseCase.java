package com.dospax.aqua.person.application.usecase;

import com.dospax.aqua.person.domain.model.Page;
import com.dospax.aqua.person.domain.model.Person;
import com.dospax.aqua.person.domain.valueobject.PageValueObject;
import com.dospax.aqua.person.domain.valueobject.PersonArea;
import com.dospax.aqua.person.domain.valueobject.PersonId;

public interface FindUseCase {
    Person findById(PersonId personId);

    Person findActiveById(PersonId personId);

    Page<Person> findAllActive(PageValueObject pageValueObject);

    Page<Person> findAllInactive(PageValueObject pageValueObject);

    Page<Person> findByArea(PageValueObject pageValueObject, PersonArea area);
}
