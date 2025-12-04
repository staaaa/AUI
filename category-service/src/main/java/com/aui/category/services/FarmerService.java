package com.aui.category.services;

import com.aui.category.dto.FarmerCreateUpdateDTO;
import com.aui.category.dto.FarmerReadDTO;
import com.aui.category.entities.Farmer;
import com.aui.category.exceptionHandlers.NotFoundException;
import com.aui.category.repositories.FarmerRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.boot.web.client.RestTemplateBuilder;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class FarmerService {
    private final FarmerRepository farmerRepository;
    private final RestTemplate restTemplate;

    public FarmerService(FarmerRepository farmerRepository, RestTemplateBuilder builder) {
        this.farmerRepository = farmerRepository;
        this.restTemplate = builder.build();
    }

    public List<FarmerReadDTO> findAll(){
        List<FarmerReadDTO> list = farmerRepository.findAll().stream().map(FarmerReadDTO::from).collect(Collectors.toList());
        if(list.isEmpty()){
            throw new NotFoundException("Farmers not found");
        }
        return list;
    }

    public FarmerReadDTO findById(UUID id){
        FarmerReadDTO farmer = farmerRepository.findById(id).map(FarmerReadDTO::from).orElse(null);
        if(farmer == null){
            throw new NotFoundException("Farmer with id " + id + " not found");
        }
        return farmer;
    }

    public FarmerReadDTO findByName(String name){
        Farmer farmerEntity = farmerRepository.findByName(name);
        if(farmerEntity == null){
             throw new NotFoundException("Farmer with name " + name + " not found");
        }
        return FarmerReadDTO.from(farmerEntity);
    }

    @Transactional
    public void deleteById(UUID id){
        if(!farmerRepository.existsById(id)){
            throw new NotFoundException("Farmer with id " + id + " not found");
        }
        farmerRepository.deleteById(id);
        // Notify element-service
        try {
            restTemplate.delete("http://localhost:8082/api/internal/farmers/" + id);
        } catch (Exception e) {
            System.err.println("Failed to notify element-service about deletion: " + e.getMessage());
        }
    }

    public void save(FarmerCreateUpdateDTO farmerDTO){
        Farmer farmer = Farmer.builder()
                .uuid(UUID.randomUUID())
                .age(farmerDTO.getAge())
                .name(farmerDTO.getName())
                .build();
        farmerRepository.save(farmer);
        
        // Notify element-service
        try {
            restTemplate.put("http://localhost:8082/api/internal/farmers/" + farmer.getUuid(), farmerDTO);
        } catch (Exception e) {
             System.err.println("Failed to notify element-service about creation: " + e.getMessage());
        }
    }

    @Transactional
    public void update(UUID id, FarmerCreateUpdateDTO farmerDTO){
        Farmer farmer = farmerRepository.findById(id).orElseThrow(() -> new NotFoundException("Farmer with id " + id + " not found"));
        farmer.setName(farmerDTO.getName());
        farmer.setAge(farmerDTO.getAge());
        farmerRepository.save(farmer);

        // Notify element-service
        try {
            restTemplate.put("http://localhost:8082/api/internal/farmers/" + farmer.getUuid(), farmerDTO);
        } catch (Exception e) {
            System.err.println("Failed to notify element-service about update: " + e.getMessage());
        }
    }
}
