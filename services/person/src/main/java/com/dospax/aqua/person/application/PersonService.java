package com.dospax.aqua.person.application;

import com.dospax.aqua.person.application.exception.BusinessException;
import com.dospax.aqua.person.application.usecase.CreateUseCase;
import com.dospax.aqua.person.application.usecase.DeleteUseCase;
import com.dospax.aqua.person.application.usecase.FindUseCase;
import com.dospax.aqua.person.application.usecase.UpdateUseCase;
import com.dospax.aqua.person.application.util.UpdateHelper;
import com.dospax.aqua.person.domain.model.Page;
import com.dospax.aqua.person.domain.model.Person;
import com.dospax.aqua.person.domain.ports.PersonRepository;
import com.dospax.aqua.person.domain.valueobject.PageValueObject;
import com.dospax.aqua.person.domain.valueobject.PersonArea;
import com.dospax.aqua.person.domain.valueobject.PersonId;
import com.dospax.aqua.person.domain.valueobject.PersonTelephone;

public class PersonService
        implements CreateUseCase, FindUseCase, UpdateUseCase, DeleteUseCase {

    private final PersonRepository personRepository;

    public PersonService(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    @Override
    public Person save(Person person) {
        validateTelephoneUniqueness(person.telephone());
        return personRepository.save(person);
    }

    @Override
    public Person findById(PersonId personId) {
        return findExistingPersonById(personId);
    }

    @Override
    public Person findActiveById(PersonId personId) {
        return personRepository
                .findActiveById(personId)
                .orElseThrow(() ->
                        new BusinessException(
                                "Person does not exists or is inactive: " + personId.getValue()
                        )
                );
    }

    @Override
    public Page<Person> findAllActive(PageValueObject pageValueObject) {
        return personRepository.findAllActive(pageValueObject);
    }

    @Override
    public Page<Person> findAllInactive(PageValueObject pageValueObject) {
        return personRepository.findAllInactive(pageValueObject);
    }

    @Override
    public Page<Person> findByArea(
            PageValueObject pageValueObject,
            PersonArea area
    ) {
        return personRepository.findByArea(pageValueObject, area);
    }

    @Override
    public void update(Person fieldsToUpdate) {
        if (fieldsToUpdate.id() == null) throw new BusinessException(
                "Person ID must be provided for update."
        );

        Person existingPerson = findExistingPersonById(fieldsToUpdate.id());

        if (fieldsToUpdate.telephone() != null) validateTelephoneUniqueness(
                fieldsToUpdate.telephone()
        );

        Person updatedPerson = UpdateHelper.updatePersonFields(
                existingPerson,
                fieldsToUpdate
        );

        personRepository.update(updatedPerson);
    }

    @Override
    public void delete(PersonId personId) {
        Person person = findExistingPersonById(personId);
        personRepository.delete(person.id());
    }

    private Person findExistingPersonById(PersonId personId) {
        return personRepository
                .findById(personId)
                .orElseThrow(() ->
                        new BusinessException(
                                "Person not found by id: " + personId.getValue()
                        )
                );
    }

    private void validateTelephoneUniqueness(PersonTelephone telephone) {
        boolean existsByTelephone = personRepository
                .findByTelephone(telephone)
                .isPresent();
        if (existsByTelephone) {
            throw new BusinessException("Telephone already in use.");
        }
    }
}
