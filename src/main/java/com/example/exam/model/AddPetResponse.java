package com.example.exam.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AddPetResponse {
    private String transactionId;
    private String dateCreated;
    private String status;
    private String name;
}
