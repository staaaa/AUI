package com.aui.category.repositories;

import com.aui.category.entities.Farmer;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface FarmerRepository extends JpaRepository<Farmer, UUID> {
    Farmer findByName(String name);
}
