package com.aui.aui.components;

import com.aui.aui.dto.Animal.AnimalCreateUpdateDTO;
import com.aui.aui.dto.Farmer.FarmerCreateUpdateDTO;
import com.aui.aui.dto.Farmer.FarmerReadDTO;
import com.aui.aui.services.AnimalService;
import com.aui.aui.services.FarmerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Scanner;
import java.util.UUID;

@Component
public class Lab2 implements CommandLineRunner {
    private final AnimalService animalService;
    private final FarmerService farmerService;

    @Autowired
    public Lab2(AnimalService animalSerivce, FarmerService farmerService) {
        this.animalService = animalSerivce;
        this.farmerService = farmerService;
    }

    @Override
    public void run(String... args) throws Exception {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Lab2 start");

            do {
                System.out.print("> ");

                String line = scanner.nextLine().trim();
                if (line.isEmpty()) continue;

                if(line.equalsIgnoreCase("help")){
                    printHelp();
                    continue;
                }
                if(line.equalsIgnoreCase("get species")){
                    printSpecies();
                    continue;
                }
                if(line.equalsIgnoreCase("get farmers")){
                    printAllFarmers();
                    continue;
                }
                if(line.equalsIgnoreCase("get animals")){
                    printAllAnimals();
                }
                if(line.equalsIgnoreCase("get farmers by uuid")){
                    String stringUuid = scanner.nextLine();
                    UUID uuid = UUID.fromString(stringUuid);
                    printFarmerByUuid(uuid);
                }
                if(line.equalsIgnoreCase("get animals by uuid")){
                    String stringUuid = scanner.nextLine();
                    UUID uuid = UUID.fromString(stringUuid);
                    printAnimalByUuid(uuid);
                    continue;
                }
                if(line.equalsIgnoreCase("create animal")){
                    createAnimal();
                    continue;
                }
                if(line.equalsIgnoreCase("create farmer")){
                    createFarmer();
                    continue;
                }
                if(line.equalsIgnoreCase("delete animal")){
                    deleteAnimalByUuid(UUID.fromString(scanner.nextLine()));
                    continue;
                }
                if(line.equalsIgnoreCase("delete farmer")){
                    deleteFarmerByUuid(UUID.fromString(scanner.nextLine()));
                }
                // EOF (Ctrl+D) -> shutdown
            } while (scanner.hasNextLine());
        }
    }

    private void printSpecies(){
        animalService.findAllSpecies().forEach(System.out::println);
    }
    private void printHelp(){
        System.out.println("Lab2 help");
        System.out.println("commands:");
        System.out.println(">help");
        System.out.println(">get species");
        System.out.println(">get farmers");
        System.out.println(">get animals");
        System.out.println(">get farmers by uuid");
        System.out.println(">get animals by uuid");
        System.out.println(">delete animal");
        System.out.println(">delete farmer");
        System.out.println(">create animal");
        System.out.println(">create farmer");
    }
    private void printAllFarmers(){
        farmerService.findAll().forEach(System.out::println);
    }
    private void printAllAnimals(){
        animalService.findAllAnimal().forEach(System.out::println);
    }
    private void printFarmerByUuid(UUID uuid){
        System.out.println(farmerService.findById(uuid));
    }
    private void printAnimalByUuid(UUID uuid){
        System.out.println(animalService.findAnimalById(uuid));
    }
    private void createAnimal(){
        Scanner scanner = new Scanner(System.in);
        String species = scanner.nextLine();
        String farmerUuid = scanner.nextLine();
        int age = Integer.parseInt(scanner.nextLine());
        float weight = Float.parseFloat(scanner.nextLine());

        FarmerReadDTO farmer = farmerService.findById(UUID.fromString(farmerUuid));
        if(farmer != null){
            animalService.save(AnimalCreateUpdateDTO.builder()
                    .weight(weight)
                    .age(age)
                    .species(species)
                    .ownerName(farmer.getName())
                    .build());
        }
    }
    private void createFarmer(){
        Scanner scanner = new Scanner(System.in);
        String name = scanner.nextLine();
        int age = Integer.parseInt(scanner.nextLine());
        farmerService.save(FarmerCreateUpdateDTO.builder()
                .name(name)
                .age(age)
                .build());
    }
    private void deleteFarmerByUuid(UUID uuid){
        farmerService.deleteById(uuid);
    }
    private void deleteAnimalByUuid(UUID uuid){
        animalService.deleteAnimal(uuid);
    }
}
