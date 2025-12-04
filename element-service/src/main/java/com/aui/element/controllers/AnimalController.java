package com.aui.element.controllers;

import com.aui.element.dto.AnimalCreateUpdateDTO;
import com.aui.element.dto.AnimalReadDTO;
import com.aui.element.entities.Species;
import com.aui.element.services.AnimalService;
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

    @GetMapping("/id/{id}")
    public ResponseEntity<AnimalReadDTO> getAnimalById(@PathVariable UUID id) {
        return ResponseEntity.ok(animalService.findAnimalById(id));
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

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> dropAnimal(@PathVariable UUID id) {
        animalService.deleteAnimal(id);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/owner/{OwnerName}")
    public ResponseEntity<Void> deleteAnimal(@PathVariable String OwnerName) {
        animalService.deleteAllAnimalsWithOwner(OwnerName);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> updateAnimal(@PathVariable UUID id, @Valid @RequestBody AnimalCreateUpdateDTO animalDTO) {
        animalService.update(id, animalDTO);
        return ResponseEntity.ok().build();
    }
}
