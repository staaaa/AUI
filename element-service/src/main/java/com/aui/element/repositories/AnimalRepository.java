package com.aui.element.repositories;

import com.aui.element.entities.Animal;
import com.aui.element.entities.Species;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface AnimalRepository extends JpaRepository<Animal, UUID> {
    List<Animal> findByFarmerName(String farmerName);

    @Query("select distinct a.species from Animal a")
    List<Species> findAllSpecies();
}
