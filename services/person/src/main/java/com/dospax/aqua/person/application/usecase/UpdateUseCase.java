package com.dospax.aqua.person.application.usecase;

import com.dospax.aqua.person.domain.model.Person;

public interface UpdateUseCase {
    void update(Person fieldsToUpdate);
}
