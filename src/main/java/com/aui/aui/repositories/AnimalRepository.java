package com.aui.aui.repositories;


import com.aui.aui.entities.Animal.Animal;
import com.aui.aui.entities.Animal.Species;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface AnimalRepository extends JpaRepository<Animal, UUID> {
    List<Animal> findByOwnerUuid(UUID owner);

    @Query("select distinct a.species from Animal a")
    List<Species> findAllSpecies();

    @Query("select a from Animal a, Farmer o where a.owner.name = :ownerName")
    List<Animal>findByOwnerName(@Param("ownerName") String ownerName);

    @Modifying
    @Query("delete from Animal a where a.owner.uuid = :owner")
    void deleteByOwnerUuid(@Param("owner") UUID owner);
}
