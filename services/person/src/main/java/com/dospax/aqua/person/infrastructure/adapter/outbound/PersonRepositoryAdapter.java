package com.dospax.aqua.person.infrastructure.adapter.outbound;

import com.dospax.aqua.person.domain.model.Page;
import com.dospax.aqua.person.domain.model.Person;
import com.dospax.aqua.person.domain.ports.PersonRepository;
import com.dospax.aqua.person.domain.valueobject.PageValueObject;
import com.dospax.aqua.person.domain.valueobject.PersonArea;
import com.dospax.aqua.person.domain.valueobject.PersonId;
import com.dospax.aqua.person.domain.valueobject.PersonTelephone;
import com.dospax.aqua.person.infrastructure.adapter.outbound.entity.PersonEntity;
import com.dospax.aqua.person.infrastructure.adapter.outbound.mapper.PersonOutboundMapper;
import com.dospax.aqua.person.infrastructure.adapter.outbound.repository.PersonPostgresRepository;
import com.dospax.aqua.person.infrastructure.adapter.outbound.util.GeneratePage;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class PersonRepositoryAdapter implements PersonRepository {
    private final PersonPostgresRepository repository;
    private final PersonOutboundMapper mapper;

    @Override
    public Person save(Person person) {
        PersonEntity entity = mapper.domainToEntity(person);
        return mapper.entityToDomain(repository.save(entity));
    }

    @Override
    public Optional<Person> findById(PersonId personId) {
        return repository.findById(personId.getValue())
                .map(mapper::entityToDomain);
    }

    @Override
    public Optional<Person> findActiveById(PersonId personId) {
        return repository.findActiveById(personId.getValue())
                .map(mapper::entityToDomain);
    }

    @Override
    public Optional<Person> findByTelephone(PersonTelephone telephone) {
        return repository.findByTelephone(telephone.getValue())
                .map(mapper::entityToDomain);
    }

    @Override
    public Page<Person> findAllActive(PageValueObject pageValueObject) {
        Pageable pageable = generatePageable(pageValueObject);

        Slice<PersonEntity> slice = repository.findAllActiveSlice(pageable);

        return GeneratePage.fromSlice(slice, pageValueObject.page, mapper::entityToDomain);
    }

    @Override
    public Page<Person> findAllInactive(PageValueObject pageValueObject) {
        Pageable pageable = generatePageable(pageValueObject);

        Slice<PersonEntity> slice = repository.findAllInactiveSlice(pageable);

        return GeneratePage.fromSlice(slice, pageValueObject.page, mapper::entityToDomain);
    }

    @Override
    public Page<Person> findByArea(PageValueObject pageValueObject, PersonArea area) {
        Pageable pageable = generatePageable(pageValueObject);

        Slice<PersonEntity> slice = repository.findByAreaSlice(area.getValue(), pageable);

        return GeneratePage.fromSlice(slice, pageValueObject.page, mapper::entityToDomain);
    }

    @Override
    public void update(Person person) {
        PersonEntity entity = mapper.domainToEntity(person);
        repository.save(entity);
    }

    @Override
    public void delete(PersonId personId) {
        repository.deleteById(personId.getValue());
    }

    private Pageable generatePageable(PageValueObject pageValueObject) {
        return PageRequest.of((pageValueObject.page - 1), pageValueObject.size);
    }
}