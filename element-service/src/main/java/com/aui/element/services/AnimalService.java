package com.aui.element.services;

import com.aui.element.dto.AnimalCreateUpdateDTO;
import com.aui.element.dto.AnimalReadDTO;
import com.aui.element.entities.Animal;
import com.aui.element.entities.Species;
import com.aui.element.exceptionHandlers.NotFoundException;
import com.aui.element.repositories.AnimalRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class AnimalService {
    private final AnimalRepository animalRepository;

    public AnimalService(AnimalRepository animalRepository) {
        this.animalRepository = animalRepository;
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
        List<AnimalReadDTO> list = animalRepository.findByFarmerName(ownerName).stream().map(AnimalReadDTO::from).collect(Collectors.toList());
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
        Animal animal = Animal.builder()
                .uuid(UUID.randomUUID())
                .age(animalDTO.getAge())
                .species(Species.valueOf(animalDTO.getSpecies()))
                .weight(animalDTO.getWeight())
                .farmerName(animalDTO.getOwnerName())
                .build();
        animalRepository.save(animal);
    }

    public void deleteAnimal(UUID id){
        if(!animalRepository.existsById(id)){
            throw new NotFoundException("Animal with id " + id + " not found");
        }
        animalRepository.deleteById(id);
    }

    public void deleteAllAnimalsWithOwner(String ownerName)
    {
        animalRepository.deleteAll(animalRepository.findByFarmerName(ownerName));
    }


    public void update(UUID id, AnimalCreateUpdateDTO animalDTO){
        Animal animal = animalRepository.findById(id).orElseThrow(() -> new NotFoundException("Animal with id " + id + " not found"));
        animal.setAge(animalDTO.getAge());
        animal.setWeight(animalDTO.getWeight());
        animal.setSpecies(Species.valueOf(animalDTO.getSpecies()));
        animal.setFarmerName(animalDTO.getOwnerName());
        animalRepository.save(animal);
    }
}
