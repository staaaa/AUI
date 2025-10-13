package com.aui.aui.components;

import com.aui.aui.dto.Farmer.FarmerReadDTO;
import com.aui.aui.entities.Animal.Animal;
import com.aui.aui.entities.Farmer.Farmer;
import com.aui.aui.entities.Animal.Species;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.io.*;
import java.util.*;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

@Component
public class Lab1 {
    @PostConstruct
    public void postConstruct() {
        //2
        Farmer John = Farmer.builder()
                .uuid(UUID.randomUUID())
                .name("John")
                .age(39)
                .animals(new ArrayList<>())
                .build();
        Farmer Bob = Farmer.builder()
                .uuid(UUID.randomUUID())
                .name("Bob")
                .age(45)
                .animals(new ArrayList<>())
                .build();
        Farmer Frank = Farmer.builder()
                .uuid(UUID.randomUUID())
                .name("Frank")
                .age(52)
                .animals(new ArrayList<>())
                .build();
        Farmer Paul = Farmer.builder()
                .uuid(UUID.randomUUID())
                .name("Paul")
                .age(33)
                .animals(new ArrayList<>())
                .build();

        List<Farmer> farmers = new ArrayList<>();
        farmers.add(John);
        farmers.add(Bob);
        farmers.add(Frank);
        farmers.add(Paul);

        // John
        Animal j1 = Animal.builder()
                .uuid(UUID.randomUUID())
                .species(Species.COW)
                .weight(420.0f)
                .age(5)
                .owner(John)
                .build();
        Animal j2 = Animal.builder()
                .uuid(UUID.randomUUID())
                .species(Species.SHEEP)
                .weight(70.0f)
                .age(2)
                .owner(John)
                .build();
        John.AddAnimal(j1);
        John.AddAnimal(j2);

        // Bob
        Animal b1 = Animal.builder()
                .uuid(UUID.randomUUID())
                .species(Species.PIG)
                .weight(110.0f)
                .age(1)
                .owner(Bob)
                .build();
        Animal b2 = Animal.builder()
                .uuid(UUID.randomUUID())
                .species(Species.PIG)
                .weight(140.0f)
                .age(3)
                .owner(Bob)
                .build();
        Animal b3 = Animal.builder()
                .uuid(UUID.randomUUID())
                .species(Species.LAMB)
                .weight(25.0f)
                .age(1)
                .owner(Bob)
                .build();
        Bob.AddAnimal(b1);
        Bob.AddAnimal(b2);
        Bob.AddAnimal(b3);

        // Frank
        Animal f1 = Animal.builder()
                .uuid(UUID.randomUUID())
                .species(Species.HORSE)
                .weight(500.0f)
                .age(7)
                .owner(Frank)
                .build();
        Frank.AddAnimal(f1);

        // Paul
        Animal p1 = Animal.builder()
                .uuid(UUID.randomUUID())
                .species(Species.COW)
                .weight(395.0f)
                .age(4)
                .owner(Paul)
                .build();
        Animal p2 = Animal.builder()
                .uuid(UUID.randomUUID())
                .species(Species.SHEEP)
                .weight(60.5f)
                .age(1)
                .owner(Paul)
                .build();
        Animal p3 = Animal.builder()
                .uuid(UUID.randomUUID())
                .species(Species.SHEEP)
                .weight(62.0f)
                .age(2)
                .owner(Paul)
                .build();
        Paul.AddAnimal(p1);
        Paul.AddAnimal(p2);
        Paul.AddAnimal(p3);

        System.out.println("-------2 (All farmers with animals)-------");
        farmers.forEach(farmer -> {
            System.out.println(farmer.toString());
        });

        //3
        Set<Farmer> allFarmers = farmers.stream()
                .collect(Collectors.toSet());

        System.out.println("-------3 (Farmers as Set)-------");
        allFarmers.stream()
                .forEach(System.out::println);

        //4
        System.out.println("-------4 (Filtered by animal count > 1, sorted by age)-------");
        List<Farmer> filteredSorted = allFarmers.stream()
                .filter(farmer -> farmer.getAnimals().size() > 1)
                .sorted(Comparator.comparing(Farmer::getAge))
                .toList();
        filteredSorted.forEach(System.out::println);

        //5
        List<FarmerReadDTO> allFarmersDTO = filteredSorted.stream()
                .map(FarmerReadDTO::from)
                .sorted()
                .collect(Collectors.toList());

        System.out.println("-------5 (DTO list sorted by natural order)-------");
        allFarmersDTO.forEach(System.out::println);

        //6
        System.out.println("-------6 (Serialization and deserialization)-------");
        File file = new File("farmers_dto.bin");
        try {
            FileOutputStream f_out = new FileOutputStream(file);
            ObjectOutputStream o_out = new ObjectOutputStream(f_out);
            o_out.writeObject(allFarmersDTO);
            o_out.close();
            f_out.close();
        }
        catch (IOException e) {
            e.printStackTrace();
        }

        List<FarmerReadDTO> loadedFarmers = new ArrayList<>();
        try{
            FileInputStream f_in = new FileInputStream(file);
            ObjectInputStream obj_in = new ObjectInputStream(f_in);
            try {
                Object obj = obj_in.readObject();
                loadedFarmers = (List<FarmerReadDTO>) obj;
                obj_in.close();
                f_in.close();
            }catch (IOException | ClassNotFoundException e){
                e.printStackTrace();
            }
        }
        catch (IOException e){
            e.printStackTrace();
        }

        loadedFarmers.forEach(farmer -> System.out.println(farmer));
        List<Float> times = new ArrayList<>();
        for(int i = 1; i < 8; i+=2){
            float time = System.nanoTime();
            ForkJoinPool forkJoinPool = new ForkJoinPool(i);
            try{
                forkJoinPool.submit(()-> allFarmers.parallelStream().forEach(farmer ->
                        {
                            System.out.println("very complicated math");
                            try {
                                TimeUnit.MILLISECONDS.sleep(200);
                            } catch (InterruptedException e) {
                                Thread.currentThread().interrupt();
                                return;
                            }
                        }))
                        .get();
            }catch (Exception e){
                e.printStackTrace();
            }
            finally {
                forkJoinPool.shutdown();
                time = System.nanoTime() - time;
                times.add(time);
            }
        }
        int i = 1;
        for(float time: times){
            System.out.println(time + " dla " + i + "wątków");
            i+=2;
        }
    }
}
