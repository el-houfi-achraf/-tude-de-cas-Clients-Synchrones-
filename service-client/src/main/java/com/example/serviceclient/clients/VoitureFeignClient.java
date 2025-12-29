package com.example.serviceclient.clients;

import com.example.serviceclient.dto.VoitureDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

/**
 * Client Feign pour le Service Voiture
 * 
 * Feign est un client HTTP déclaratif qui réduit fortement le code boilerplate.
 * Il suffit de définir une interface avec les annotations Spring MVC.
 * 
 * Avantages de Feign :
 * - Code minimal et très lisible
 * - Pas de build d'URL manuel
 * - Pas de logique HTTP bas niveau
 * - Intégration automatique avec Eureka/Consul
 * - Support natif du load balancing
 * 
 * Le nom "SERVICE-VOITURE" est résolu automatiquement via le Service Discovery.
 */
@FeignClient(name = "SERVICE-VOITURE")
public interface VoitureFeignClient {
    
    /**
     * Récupère la voiture d'un client
     * @param clientId ID du client
     * @return VoitureDTO
     */
    @GetMapping("/api/voitures/byClient/{clientId}")
    VoitureDTO getVoitureByClientId(@PathVariable("clientId") Long clientId);
    
    /**
     * Récupère toutes les voitures
     * @return Liste de VoitureDTO
     */
    @GetMapping("/api/voitures")
    List<VoitureDTO> getAllVoitures();
    
    /**
     * Récupère une voiture par son ID
     * @param id ID de la voiture
     * @return VoitureDTO
     */
    @GetMapping("/api/voitures/{id}")
    VoitureDTO getVoitureById(@PathVariable("id") Long id);
    
    /**
     * Récupère toutes les voitures d'un client
     * @param clientId ID du client
     * @return Liste de VoitureDTO
     */
    @GetMapping("/api/voitures/client/{clientId}/all")
    List<VoitureDTO> getAllVoituresByClientId(@PathVariable("clientId") Long clientId);
}
