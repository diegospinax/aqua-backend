package com.dospax.aqua.person.infrastructure.config;

import com.dospax.aqua.person.application.PersonService;
import com.dospax.aqua.person.infrastructure.adapter.outbound.PersonRepositoryAdapter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ServiceConfig {

    private final PersonRepositoryAdapter repositoryAdapter;

    public ServiceConfig(PersonRepositoryAdapter repositoryAdapter) {
        this.repositoryAdapter = repositoryAdapter;
    }

    @Bean
    public PersonService personService() {
        return new PersonService(repositoryAdapter);
    }
}
