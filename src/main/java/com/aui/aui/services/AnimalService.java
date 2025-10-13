package com.aui.aui.services;


import com.aui.aui.exceptionHandlers.ExceptionTypes.NotFoundException;
import com.aui.aui.exceptionHandlers.RestExceptionHandler;
import com.aui.aui.dto.Animal.AnimalCreateUpdateDTO;
import com.aui.aui.dto.Animal.AnimalReadDTO;
import com.aui.aui.entities.Animal.Animal;
import com.aui.aui.entities.Farmer.Farmer;
import com.aui.aui.entities.Animal.Species;
import com.aui.aui.repositories.AnimalRepository;
import com.aui.aui.repositories.FarmerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class AnimalService {
    private final AnimalRepository animalRepository;
    private final FarmerRepository farmerRepository;

    public AnimalService(AnimalRepository animalRepository, FarmerRepository farmerRepository,  RestExceptionHandler restExceptionHandler) {
        this.animalRepository = animalRepository;
        this.farmerRepository = farmerRepository;
    }

    public List<AnimalReadDTO> findAllAnimal(){
        List<AnimalReadDTO> list = animalRepository.findAll().stream().map(AnimalReadDTO::from).collect(Collectors.toList());
        if(list.isEmpty()){
            throw new NotFoundException("Animals not found");
        }
        return list;
    }

    public AnimalReadDTO findAnimalById(UUID id){
        AnimalReadDTO animal = animalRepository.findById(id).map(AnimalReadDTO::from).orElse(null);
        if(animal == null){
            throw new NotFoundException("Animal with id " + id + " not found");
        }
        return animal;
    }

    public List<AnimalReadDTO> findAnimalByOwner(String ownerName){
        List<AnimalReadDTO> list = animalRepository.findByOwnerName(ownerName).stream().map(AnimalReadDTO::from).collect(Collectors.toList());
        if(list.isEmpty()){
            throw new NotFoundException("Animals with owner's name " + ownerName + " not found");
        }
        return list;
    }

    public List<Species> findAllSpecies(){
        List<Species> list = animalRepository.findAllSpecies();
        if(list.isEmpty()){
            throw new NotFoundException("No species found");
        }
        return list;
    }

    public void save(AnimalCreateUpdateDTO animalDTO){
        Optional<Farmer> owner = farmerRepository.findByNameWithAnimals(animalDTO.getOwnerName());
        if(owner.isPresent()){
            Animal animal = Animal.builder()
                    .uuid(UUID.randomUUID())
                    .age(animalDTO.getAge())
                    .species(Species.valueOf(animalDTO.getSpecies()))
                    .weight(animalDTO.getWeight())
                    .owner(owner.get())
                    .build();
            animalRepository.save(animal);
        }
    }

    public void deleteAnimal(UUID id){
        if(!animalRepository.existsById(id)){
            throw new NotFoundException("Animal with id " + id + " not found");
        }
        animalRepository.deleteById(id);
    }
}
