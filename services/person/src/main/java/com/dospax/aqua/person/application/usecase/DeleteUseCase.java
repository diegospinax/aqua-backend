package com.dospax.aqua.person.application.usecase;

import com.dospax.aqua.person.domain.valueobject.PersonId;

public interface DeleteUseCase {
    void deactivate(PersonId personId);
}
