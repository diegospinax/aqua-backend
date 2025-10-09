package com.dospax.aqua.person.application.usecase;

import com.dospax.aqua.person.domain.model.Person;

public interface CreateUseCase {
    Person save(Person person);
}
