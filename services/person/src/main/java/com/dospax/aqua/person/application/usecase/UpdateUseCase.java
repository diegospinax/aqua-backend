package com.dospax.aqua.person.application.usecase;

import com.dospax.aqua.person.domain.model.Person;
import com.dospax.aqua.person.domain.valueobject.PersonId;

public interface UpdateUseCase {
    void update(Person fieldsToUpdate);
    void activate(PersonId personId);
}
