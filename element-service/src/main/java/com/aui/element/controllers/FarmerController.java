package com.aui.element.controllers;

import com.aui.element.dto.FarmerCreateUpdateDTO;
import com.aui.element.services.FarmerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/internal/farmers")
@RequiredArgsConstructor
public class FarmerController {
    private final FarmerService farmerService;

    @PutMapping("/{id}")
    public ResponseEntity<Void> createOrUpdate(@PathVariable UUID id, @RequestBody FarmerCreateUpdateDTO dto) {
        farmerService.createOrUpdate(id, dto);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        farmerService.delete(id);
        return ResponseEntity.ok().build();
    }
}
