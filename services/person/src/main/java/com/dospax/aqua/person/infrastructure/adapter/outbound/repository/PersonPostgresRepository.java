package com.dospax.aqua.person.infrastructure.adapter.outbound.repository;

import com.dospax.aqua.person.domain.model.Area;
import com.dospax.aqua.person.domain.valueobject.PersonArea;
import com.dospax.aqua.person.infrastructure.adapter.outbound.entity.PersonEntity;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;
import java.util.UUID;

public interface PersonPostgresRepository extends JpaRepository<PersonEntity, UUID> {

    @Query("SELECT p FROM PersonEntity p")
    Slice<PersonEntity> findAllSlice(Pageable pageable);

    Optional<PersonEntity> findByTelephone(String telephone);

    @Query("SELECT p FROM PersonEntity p where p.area = :area")
    Slice<PersonEntity> findByAreaSlice(Area area, Pageable pageable);
}
