package com.example.exam.controller;

import com.example.exam.model.AddPetResponse;
import com.example.exam.model.PetRequest;
import com.example.exam.model.PetResponse;
import com.example.exam.service.PetService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pet")
public class PetController {

    private final PetService petService;

    public PetController(PetService petService) {
        this.petService = petService;
    }

    @GetMapping("/{petId}")
    public ResponseEntity<PetResponse> getPet(@PathVariable Long petId) {
        return ResponseEntity.ok(petService.getPet(petId));
    }

    @PostMapping
    public ResponseEntity<AddPetResponse> addPet(@RequestBody PetRequest petRequest) {
        return ResponseEntity.ok(petService.addPet(petRequest));
    }
}
