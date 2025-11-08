package com.dospax.aqua.person.infrastructure.adapter.inbound;

import com.dospax.aqua.person.application.usecase.CreateUseCase;
import com.dospax.aqua.person.application.usecase.DeleteUseCase;
import com.dospax.aqua.person.application.usecase.FindUseCase;
import com.dospax.aqua.person.application.usecase.UpdateUseCase;
import com.dospax.aqua.person.domain.model.Page;
import com.dospax.aqua.person.domain.model.Person;
import com.dospax.aqua.person.domain.valueobject.PageValueObject;
import com.dospax.aqua.person.domain.valueobject.PersonArea;
import com.dospax.aqua.person.domain.valueobject.PersonId;
import com.dospax.aqua.person.infrastructure.adapter.inbound.mapper.PersonInboundMapper;
import com.dospax.aqua.person.infrastructure.adapter.outbound.util.GeneratePage;
import com.dospax.aqua.person.infrastructure.dto.PersonRequest;
import com.dospax.aqua.person.infrastructure.dto.PersonResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/persons")
@RequiredArgsConstructor
public class PersonController {
    private final CreateUseCase createUseCase;
    private final FindUseCase findUseCase;
    private final UpdateUseCase updateUseCase;
    private final DeleteUseCase deleteUseCase;
    private final PersonInboundMapper mapper;

    @PostMapping
    public ResponseEntity<PersonResponse> createPerson(@RequestBody PersonRequest personRequest) {
        Person requestDomain = mapper.createRequestToDomain(personRequest);
        Person domain = createUseCase.save(requestDomain);
        return new ResponseEntity<>(mapper.domainToResponse(domain), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<Page<PersonResponse>> getPersonsPaginated(@RequestParam(defaultValue = "1") int page,
                                                                       @RequestParam(defaultValue = "5") int size) {
        Page<Person> domainPage = findUseCase.findAll(new PageValueObject(size, page));

        Page<PersonResponse> responsePage = GeneratePage.fromPage(domainPage, mapper::domainToResponse);

        return new ResponseEntity<>(responsePage, HttpStatus.OK);
    }

    @GetMapping("/inactive")
    public ResponseEntity<Page<PersonResponse>> getInactivePersonsPaginated(@RequestParam(defaultValue = "1") int page,
                                                                    @RequestParam(defaultValue = "5") int size) {
        Page<Person> domainPage = findUseCase.findAllInactive(new PageValueObject(size, page));

        Page<PersonResponse> responsePage = GeneratePage.fromPage(domainPage, mapper::domainToResponse);

        return new ResponseEntity<>(responsePage, HttpStatus.OK);
    }

    @GetMapping("/area")
    public ResponseEntity<Page<PersonResponse>> getPersonsPaginatedByArea(@RequestParam(defaultValue = "1") int page,
                                                                             @RequestParam(defaultValue = "5") int size,
                                                                             @RequestParam(required = false) String area) {
        Page<Person> domainPage = findUseCase.findByArea(new PageValueObject(size, page), new PersonArea(area));

        Page<PersonResponse> responsePage = GeneratePage.fromPage(domainPage, mapper::domainToResponse);

        return new ResponseEntity<>(responsePage, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PersonResponse> getPersonById(@PathVariable String id) {
        Person domain = findUseCase.findById(new PersonId(id));
        return new ResponseEntity<>(mapper.domainToResponse(domain), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> updatePerson(@PathVariable("id") String id, @RequestBody PersonRequest personRequest) {
        Person requestDomain = mapper.updateRequestToDomain(personRequest.withId(id));
        updateUseCase.update(requestDomain);

        return ResponseEntity.noContent().build();
    }

    @PutMapping("/activate/{id}")
    public ResponseEntity<Void> activatePerson(@PathVariable("id") String id) {
        updateUseCase.activate(new PersonId(id));
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deactivatePerson(@PathVariable("id") String id) {
        deleteUseCase.deactivate(new PersonId(id));
        return ResponseEntity.noContent().build();
    }
}
