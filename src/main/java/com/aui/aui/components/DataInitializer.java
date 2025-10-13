package com.aui.aui.components;

import com.aui.aui.dto.Animal.AnimalCreateUpdateDTO;
import com.aui.aui.dto.Farmer.FarmerCreateUpdateDTO;
import com.aui.aui.entities.Animal.Species;
import com.aui.aui.services.AnimalService;
import com.aui.aui.services.FarmerService;
import jakarta.annotation.PostConstruct;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class DataInitializer {
    private final AnimalService animalService;
    private final FarmerService farmerService;
    private final Random random = new Random();


    @Autowired
    public DataInitializer(AnimalService animalService, FarmerService farmerService) {
        this.animalService = animalService;
        this.farmerService = farmerService;
    }


    @PostConstruct
    @Transactional
    public void init() {
        for (int i = 1; i <= 10; i++) {
            //Create random farmer
            FarmerCreateUpdateDTO farmer = FarmerCreateUpdateDTO.builder()
                    .age(18 + random.nextInt(53))
                    .name("Farmer " + i)
                    .build();

            farmerService.save(farmer);

            //Create a list of random animals for this farmer
            List<Species> speciesList = new ArrayList<>(Arrays.asList(Species.values()));
            Collections.shuffle(speciesList, random);
            int animalsCount = 3 + random.nextInt(3);

            //generate random animals
            for (int j = 0; j < animalsCount && j < speciesList.size(); j++) {
                Species species = speciesList.get(j);
                AnimalCreateUpdateDTO animal = AnimalCreateUpdateDTO.builder()
                        .age(generateAgeForSpecies(species))
                        .species(species.toString())
                        .weight(generateWeightForSpecies(species))
                        .ownerName(farmer.getName())
                        .build();
                animalService.save(animal);
            }
        }
    }

    private int generateAgeForSpecies(Species s) {
        return switch (s) {
            case COW, HORSE -> 2 + random.nextInt(10);
            case SHEEP -> 1 + random.nextInt(8);
            case PIG -> 1 + random.nextInt(6);
            case LAMB -> random.nextInt(2);
            default -> 1 + random.nextInt(5);
        };
    }

    private int generateWeightForSpecies(Species s) {
        return switch (s) {
            case COW -> random.nextInt(400, 900);
            case HORSE -> random.nextInt(350, 700);
            case SHEEP -> random.nextInt(45, 120);
            case PIG -> random.nextInt(50, 350);
            case LAMB -> random.nextInt(5, 40);
            default -> random.nextInt(10, 100);
        };
    }
}
