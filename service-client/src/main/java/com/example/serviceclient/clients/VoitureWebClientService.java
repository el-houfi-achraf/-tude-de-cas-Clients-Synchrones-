package com.example.serviceclient.clients;

import com.example.serviceclient.dto.VoitureDTO;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

/**
 * Service utilisant WebClient pour appeler le Service Voiture
 * 
 * WebClient est un client réactif (non-bloquant) de Spring WebFlux.
 * Dans ce TP, on l'utilise en mode synchrone avec block() pour comparer
 * équitablement avec RestTemplate et Feign.
 * 
 * Mode de fonctionnement :
 * - WebClient retourne un Mono<T> ou Flux<T> (types réactifs)
 * - block() convertit le Mono en valeur synchrone
 * - En production, on préfère utiliser les opérateurs réactifs
 * 
 * Pourquoi WebClient même en synchrone ?
 * - API plus moderne et fluide que RestTemplate
 * - Meilleure gestion des erreurs
 * - Plus flexible pour les transformations
 * - Prêt pour une migration vers le mode réactif
 */
@Service
public class VoitureWebClientService {
    
    private final WebClient webClient;
    private static final String SERVICE_URL = "http://SERVICE-VOITURE";
    
    public VoitureWebClientService(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder
                .baseUrl(SERVICE_URL)
                .build();
    }
    
    /**
     * Récupère la voiture d'un client (mode synchrone avec block())
     * @param clientId ID du client
     * @return VoitureDTO
     */
    public VoitureDTO getVoitureByClientId(Long clientId) {
        return webClient
                .get()
                .uri("/api/voitures/byClient/{clientId}", clientId)
                .retrieve()
                .bodyToMono(VoitureDTO.class)
                .block(); // Conversion en mode synchrone
    }
    
    /**
     * Récupère toutes les voitures (mode synchrone)
     * @return Liste de VoitureDTO
     */
    public List<VoitureDTO> getAllVoitures() {
        return webClient
                .get()
                .uri("/api/voitures")
                .retrieve()
                .bodyToFlux(VoitureDTO.class)
                .collectList()
                .block();
    }
    
    /**
     * Récupère une voiture par son ID (mode synchrone)
     * @param id ID de la voiture
     * @return VoitureDTO
     */
    public VoitureDTO getVoitureById(Long id) {
        return webClient
                .get()
                .uri("/api/voitures/{id}", id)
                .retrieve()
                .bodyToMono(VoitureDTO.class)
                .block();
    }
    
    /**
     * Récupère toutes les voitures d'un client (mode synchrone)
     * @param clientId ID du client
     * @return Liste de VoitureDTO
     */
    public List<VoitureDTO> getAllVoituresByClientId(Long clientId) {
        return webClient
                .get()
                .uri("/api/voitures/client/{clientId}/all", clientId)
                .retrieve()
                .bodyToFlux(VoitureDTO.class)
                .collectList()
                .block();
    }
}
