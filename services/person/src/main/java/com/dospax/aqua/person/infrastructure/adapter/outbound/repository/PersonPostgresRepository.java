package com.dospax.aqua.person.infrastructure.adapter.outbound.repository;

import com.dospax.aqua.person.domain.model.Area;
import com.dospax.aqua.person.infrastructure.adapter.outbound.entity.PersonEntity;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;
import java.util.UUID;

public interface PersonPostgresRepository extends JpaRepository<PersonEntity, UUID> {

    @Query("SELECT p FROM PersonEntity p WHERE p.isActive = true")
    Slice<PersonEntity> findAllActiveSlice(Pageable pageable);

    @Query("SELECT p FROM PersonEntity p WHERE p.isActive = false")
    Slice<PersonEntity> findAllInactiveSlice(Pageable pageable);

    Optional<PersonEntity> findByTelephone(String telephone);

    @Query("SELECT p FROM PersonEntity p WHERE p.id = :personId AND p.isActive = true")
    Optional<PersonEntity> findById(UUID personId);

    @Query("SELECT p FROM PersonEntity p where p.area = :area and p.isActive = true")
    Slice<PersonEntity> findActiveByAreaSlice(Area area, Pageable pageable);

    @Modifying
    @Query("UPDATE PersonEntity p SET p.isActive = false WHERE p.id = :value")
    void deactivate(UUID value);

    @Modifying
    @Query("UPDATE PersonEntity p SET p.isActive = true WHERE p.id = :value")
    void activate(UUID value);
}
