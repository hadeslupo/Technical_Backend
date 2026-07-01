package com.example.exam.client;

import com.example.exam.model.PetRequest;
import com.example.exam.model.PetResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.RestClientException;

@Slf4j
@Component
public class PetStoreClient {

    private final RestTemplate restTemplate;
    private final String baseUrl = "https://petstore.swagger.io/v2";

    public PetStoreClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public PetResponse getPet(Long petId) {
        String url = baseUrl + "/pet/" + petId;
        try {
            return restTemplate.getForObject(url, PetResponse.class);

        } catch (RestClientException e) {
            log.info(" swagger: {}", e.getMessage());
            throw new RuntimeException("Error fetching pet from external API: " + e.getMessage(), e);
        }
    }

    public PetResponse addPet(PetRequest petRequest) {
        String url = baseUrl + "/pet";
        try {
            return restTemplate.postForObject(url, petRequest, PetResponse.class);
        } catch (RestClientException e) {
            throw new RuntimeException("Error adding pet to external API: " + e.getMessage(), e);
        }
    }
}
