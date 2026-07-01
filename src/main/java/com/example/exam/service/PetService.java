package com.example.exam.service;

import com.example.exam.client.PetStoreClient;
import com.example.exam.model.AddPetResponse;
import com.example.exam.model.PetRequest;
import com.example.exam.model.PetResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Slf4j
@Service
public class PetService {

    private final PetStoreClient petStoreClient;

    public PetService(PetStoreClient petStoreClient) {
        this.petStoreClient = petStoreClient;
    }

    public PetResponse getPet(Long petId) {
        PetResponse response = petStoreClient.getPet(petId);
        log.info("Retrieved Pet: {}", response);
        return response;
    }

    public AddPetResponse addPet(PetRequest petRequest) {
        PetResponse response = petStoreClient.addPet(petRequest);
        log.info("Pet created in external API: {}", response);

        return AddPetResponse.builder()
                .transactionId(UUID.randomUUID().toString())
                .dateCreated(LocalDateTime.now().toString())
                .status(petRequest.getStatus())
                .name(petRequest.getName())
                .build();
    }
}
