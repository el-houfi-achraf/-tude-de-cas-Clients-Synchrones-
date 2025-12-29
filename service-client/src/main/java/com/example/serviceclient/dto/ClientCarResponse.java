package com.example.serviceclient.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO de réponse enrichie pour le client
 * Contient les informations du client et sa voiture
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClientCarResponse {
    
    private Long clientId;
    private String clientName;
    private VoitureDTO voiture;
    private String method; // rest, feign, ou webclient
    private long responseTimeMs; // temps de réponse
}
