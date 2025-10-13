package com.aui.aui.controllers;

import com.aui.aui.dto.Farmer.FarmerCreateUpdateDTO;
import com.aui.aui.dto.Farmer.FarmerReadDTO;
import com.aui.aui.services.FarmerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/farmers")
@RequiredArgsConstructor
public class FarmerController {
    private final FarmerService farmerService;

    @GetMapping
    public ResponseEntity<List<FarmerReadDTO>> getAllFarmers() {
        return ResponseEntity.ok(farmerService.findAll());
    }

    @GetMapping("/id={id}")
    public ResponseEntity<FarmerReadDTO> getFarmer(@PathVariable UUID id){
        return ResponseEntity.ok(farmerService.findById(id));
    }

    @GetMapping("/name={name}")
    public ResponseEntity<FarmerReadDTO> getFarmerByName(@PathVariable String name){
        return ResponseEntity.ok(farmerService.findByName(name));
    }

    @DeleteMapping("/dropFarmer")
    public ResponseEntity<Void> deleteFarmer(@RequestBody UUID id){
        farmerService.deleteById(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/addFarmer")
    public ResponseEntity<Void> addAnimal(@Valid @RequestBody FarmerCreateUpdateDTO farmerReadDTO){
        farmerService.save(farmerReadDTO);
        return ResponseEntity.ok().build();
    }
}
