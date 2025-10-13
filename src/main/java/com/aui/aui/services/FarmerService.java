package com.aui.aui.services;

import com.aui.aui.dto.Farmer.FarmerCreateUpdateDTO;
import com.aui.aui.dto.Farmer.FarmerReadDTO;
import com.aui.aui.entities.Farmer.Farmer;
import com.aui.aui.exceptionHandlers.ExceptionTypes.NotFoundException;
import com.aui.aui.repositories.AnimalRepository;
import com.aui.aui.repositories.FarmerRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class FarmerService {
    private final FarmerRepository farmerRepository;
    private final AnimalRepository animalRepository;

    public FarmerService(FarmerRepository farmerRepository,  AnimalRepository animalRepository) {
        this.farmerRepository = farmerRepository;
        this.animalRepository = animalRepository;
    }

    public List<FarmerReadDTO> findAll(){
        List<FarmerReadDTO> list = farmerRepository.findAllWithAnimals().stream().map(FarmerReadDTO::from).collect(Collectors.toList());
        if(list.isEmpty()){
            throw new NotFoundException("Farmers not found");
        }
        return list;
    }

    public FarmerReadDTO findById(UUID id){
        FarmerReadDTO farmer = farmerRepository.findByUuidWithAnimals(id).map(FarmerReadDTO::from).orElse(null);
        if(farmer == null){
            throw new NotFoundException("Farmer with id " + id + " not found");
        }
        return farmer;
    }

    public FarmerReadDTO findByName(String name){
        FarmerReadDTO farmer = farmerRepository.findByNameWithAnimals(name).map(FarmerReadDTO::from).orElse(null);
        if(farmer == null){
            throw new NotFoundException("Farmer with name " + name + " not found");
        }
        return farmer;
    }

    @Transactional
    public void deleteById(UUID id){
        FarmerReadDTO farmer = farmerRepository.findById(id).map(FarmerReadDTO::from).orElse(null);
        if(farmer == null){
            throw new NotFoundException("Farmer with id " + id + " not found");
        }
        farmerRepository.deleteById(id);
    }

    public void save(FarmerCreateUpdateDTO farmer){
        farmerRepository.save(Farmer.builder()
                .uuid(UUID.randomUUID())
                .age(farmer.getAge())
                .name(farmer.getName())
                .build());
    }
}
