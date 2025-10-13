package com.aui.aui.controllers;

import com.aui.aui.dto.Animal.AnimalCreateUpdateDTO;
import com.aui.aui.dto.Animal.AnimalReadDTO;
import com.aui.aui.entities.Animal.Species;
import com.aui.aui.services.AnimalService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
@RestController
@RequestMapping("/api/animals")
@RequiredArgsConstructor
public class AnimalController {

    private final AnimalService animalService;
    @GetMapping
    public ResponseEntity<List<AnimalReadDTO>> getAllAnimals() {
        return ResponseEntity.ok(animalService.findAllAnimal());
    }

    @GetMapping("/{name}")
    public ResponseEntity<List<AnimalReadDTO>> getAnimalByOwnerName(@PathVariable String name) {
        return ResponseEntity.ok(animalService.findAnimalByOwner(name));
    }

    @GetMapping("/allSpecies")
    public ResponseEntity<List<Species>> getAllSpecies() {
        return ResponseEntity.ok(animalService.findAllSpecies());
    }

    @PostMapping("/addAnimal")
    public ResponseEntity<Void> addAnimal(@Valid @RequestBody AnimalCreateUpdateDTO animalCreateUpdateDTO) {
        animalService.save(animalCreateUpdateDTO);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/dropAnimal")
    public ResponseEntity<Void> dropAnimal(@RequestBody UUID animalUUID) {
        animalService.deleteAnimal(animalUUID);
        return ResponseEntity.ok().build();
    }

}
