package com.aui.element.services;

import com.aui.element.dto.FarmerCreateUpdateDTO;
import com.aui.element.entities.Farmer;
import com.aui.element.exceptionHandlers.NotFoundException;
import com.aui.element.repositories.FarmerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class FarmerService {
    private final FarmerRepository farmerRepository;

    public FarmerService(FarmerRepository farmerRepository) {
        this.farmerRepository = farmerRepository;
    }

    public void createOrUpdate(UUID id, FarmerCreateUpdateDTO dto) {
        Farmer farmer = farmerRepository.findById(id).orElse(Farmer.builder().uuid(id).build());
        farmer.setName(dto.getName());
        farmerRepository.save(farmer);
    }

    @Transactional
    public void delete(UUID id) {
        if (farmerRepository.existsById(id)) {
            farmerRepository.deleteById(id);
        }
    }
}
