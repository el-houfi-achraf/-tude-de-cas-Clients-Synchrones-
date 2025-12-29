package com.example.servicevoiture.controllers;

import com.example.servicevoiture.entities.Voiture;
import com.example.servicevoiture.repositories.VoitureRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Contrôleur REST pour le Service Voiture
 * 
 * Expose l'API des voitures pour les tests de performance.
 * Inclut un délai artificiel optionnel pour rendre les comparaisons plus visibles.
 */
@RestController
@RequestMapping("/api/voitures")
public class VoitureController {
    
    private final VoitureRepository voitureRepository;
    
    /**
     * Délai artificiel en ms pour simuler un traitement (optionnel)
     * Rend les différences entre clients HTTP plus observables.
     * Configurable via application.yml : voiture.delay-ms=20
     */
    @Value("${voiture.delay-ms:0}")
    private int delayMs;
    
    public VoitureController(VoitureRepository voitureRepository) {
        this.voitureRepository = voitureRepository;
    }
    
    /**
     * Simule un temps de traitement si configuré
     */
    private void simulateProcessingTime() {
        if (delayMs > 0) {
            try {
                Thread.sleep(delayMs);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
    
    /**
     * GET /api/voitures
     * Récupère toutes les voitures
     */
    @GetMapping
    public List<Voiture> findAll() {
        simulateProcessingTime();
        return voitureRepository.findAll();
    }
    
    /**
     * GET /api/voitures/{id}
     * Récupère une voiture par son ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<Voiture> findById(@PathVariable Long id) {
        simulateProcessingTime();
        return voitureRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    /**
     * GET /api/voitures/byClient/{clientId}
     * Récupère la voiture d'un client (endpoint principal pour les tests)
     * 
     * Retour JSON (petit : 3 à 10 Ko maximum)
     * Exemple:
     * {
     *   "id": 10,
     *   "marque": "Toyota",
     *   "modele": "Yaris",
     *   "clientId": 1
     * }
     */
    @GetMapping("/byClient/{clientId}")
    public ResponseEntity<Voiture> findByClientId(@PathVariable Long clientId) {
        simulateProcessingTime();
        return voitureRepository.findFirstByClientId(clientId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    /**
     * GET /api/voitures/client/{clientId}/all
     * Récupère toutes les voitures d'un client
     */
    @GetMapping("/client/{clientId}/all")
    public List<Voiture> findAllByClientId(@PathVariable Long clientId) {
        simulateProcessingTime();
        return voitureRepository.findByClientId(clientId);
    }
    
    /**
     * GET /api/voitures/health
     * Endpoint de santé pour vérifier que le service fonctionne
     */
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Service Voiture OK - " + voitureRepository.count() + " voitures");
    }
}
