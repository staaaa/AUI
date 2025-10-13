package com.aui.aui.repositories;

import com.aui.aui.entities.Farmer.Farmer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface FarmerRepository extends JpaRepository<Farmer, UUID> {
    Farmer findByName(String name);

    @Query("select distinct f from Farmer f left join fetch f.animals")
    List<Farmer> findAllWithAnimals();

    @Query("select distinct f from Farmer f left join fetch f.animals where f.uuid = :uuid")
    Optional<Farmer> findByUuidWithAnimals(@Param("uuid") UUID uuid);

    @Query("select distinct f from Farmer f left join fetch f.animals where f.name = :name")
    Optional<Farmer> findByNameWithAnimals(@Param("name") String name);
}
