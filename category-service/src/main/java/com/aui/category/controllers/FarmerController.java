package com.aui.category.controllers;

import com.aui.category.dto.FarmerCreateUpdateDTO;
import com.aui.category.dto.FarmerReadDTO;
import com.aui.category.services.FarmerService;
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
    public ResponseEntity<Void> addFarmer(@Valid @RequestBody FarmerCreateUpdateDTO farmerReadDTO){
        farmerService.save(farmerReadDTO);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> updateFarmer(@PathVariable UUID id, @Valid @RequestBody FarmerCreateUpdateDTO farmerDTO){
        farmerService.update(id, farmerDTO);
        return ResponseEntity.ok().build();
    }
}
