package com.example.serviceclient.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO pour représenter une voiture reçue du Service Voiture
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class VoitureDTO {
    
    private Long id;
    private String marque;
    private String modele;
    private Long clientId;
}
