package com.aui.element.repositories;

import com.aui.element.entities.Farmer;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;
import java.util.Optional;

public interface FarmerRepository extends JpaRepository<Farmer, UUID> {
    Optional<Farmer> findByName(String name);
}
