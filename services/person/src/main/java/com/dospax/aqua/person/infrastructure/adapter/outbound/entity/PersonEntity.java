package com.dospax.aqua.person.infrastructure.adapter.outbound.entity;

import com.dospax.aqua.person.domain.model.Area;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity(name = "PersonEntity")
@Table(name = "persons")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PersonEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String name;
    private String lastname;
    private String telephone;
    private String color;
    @Enumerated(EnumType.STRING)
    private Area area;
    private Boolean isActive;
}