package com.example.serviceclient.controllers;

import com.example.serviceclient.clients.VoitureFeignClient;
import com.example.serviceclient.clients.VoitureWebClientService;
import com.example.serviceclient.dto.ClientCarResponse;
import com.example.serviceclient.dto.VoitureDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

/**
 * Contrôleur REST pour le Service Client
 * 
 * Ce contrôleur expose 3 endpoints identiques utilisant différentes méthodes HTTP :
 * - /api/clients/{id}/car/rest      → RestTemplate (synchrone classique)
 * - /api/clients/{id}/car/feign     → OpenFeign (déclaratif)
 * - /api/clients/{id}/car/webclient → WebClient (réactif en mode sync)
 * 
 * Chaque endpoint :
 * - Appelle le Service Voiture via le nom logique (SERVICE-VOITURE)
 * - Mesure le temps de réponse
 * - Retourne le JSON de la voiture avec les métadonnées
 * 
 * Cette structure permet une comparaison équitable des 3 techniques.
 */
@RestController
@RequestMapping("/api/clients")
public class ClientController {
    
    private final RestTemplate restTemplate;
    private final VoitureFeignClient feignClient;
    private final VoitureWebClientService webClientService;
    
    private static final String SERVICE_VOITURE_URL = "http://SERVICE-VOITURE";
    
    // Simulation de données clients (pas de BDD pour ce TP)
    private static final Map<Long, String> CLIENTS = new HashMap<>() {{
        put(1L, "Ahmed");
        put(2L, "Fatima");
        put(3L, "Mohammed");
        put(4L, "Khadija");
        put(5L, "Youssef");
        put(6L, "Amina");
        put(7L, "Omar");
    }};
    
    public ClientController(RestTemplate restTemplate, 
                           VoitureFeignClient feignClient,
                           VoitureWebClientService webClientService) {
        this.restTemplate = restTemplate;
        this.feignClient = feignClient;
        this.webClientService = webClientService;
    }
    
    // ================================================================
    // MÉTHODE 1 : RestTemplate (synchrone classique)
    // ================================================================
    
    /**
     * GET /api/clients/{id}/car/rest
     * 
     * Utilise RestTemplate pour appeler le Service Voiture.
     * RestTemplate est simple mais considéré comme "ancien".
     * 
     * Code typique :
     * - Construction manuelle de l'URL
     * - Appel getForObject ou getForEntity
     * - Mapping automatique vers le DTO
     */
    @GetMapping("/{id}/car/rest")
    public ResponseEntity<ClientCarResponse> getCarByRestTemplate(@PathVariable Long id) {
        long startTime = System.currentTimeMillis();
        
        try {
            // Appel via RestTemplate avec le nom logique du service
            String url = SERVICE_VOITURE_URL + "/api/voitures/byClient/" + id;
            VoitureDTO voiture = restTemplate.getForObject(url, VoitureDTO.class);
            
            long responseTime = System.currentTimeMillis() - startTime;
            
            ClientCarResponse response = ClientCarResponse.builder()
                    .clientId(id)
                    .clientName(CLIENTS.getOrDefault(id, "Client " + id))
                    .voiture(voiture)
                    .method("RestTemplate")
                    .responseTimeMs(responseTime)
                    .build();
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            long responseTime = System.currentTimeMillis() - startTime;
            
            ClientCarResponse response = ClientCarResponse.builder()
                    .clientId(id)
                    .clientName(CLIENTS.getOrDefault(id, "Client " + id))
                    .voiture(null)
                    .method("RestTemplate")
                    .responseTimeMs(responseTime)
                    .build();
            
            return ResponseEntity.status(503).body(response);
        }
    }
    
    // ================================================================
    // MÉTHODE 2 : OpenFeign (déclaratif)
    // ================================================================
    
    /**
     * GET /api/clients/{id}/car/feign
     * 
     * Utilise OpenFeign pour appeler le Service Voiture.
     * Feign réduit fortement le code : pas de build d'URL manuel.
     * 
     * Code typique :
     * - Simple appel de méthode sur l'interface Feign
     * - Tout le mapping est géré automatiquement
     * - Très lisible et maintenable
     */
    @GetMapping("/{id}/car/feign")
    public ResponseEntity<ClientCarResponse> getCarByFeign(@PathVariable Long id) {
        long startTime = System.currentTimeMillis();
        
        try {
            // Appel via Feign - code minimal !
            VoitureDTO voiture = feignClient.getVoitureByClientId(id);
            
            long responseTime = System.currentTimeMillis() - startTime;
            
            ClientCarResponse response = ClientCarResponse.builder()
                    .clientId(id)
                    .clientName(CLIENTS.getOrDefault(id, "Client " + id))
                    .voiture(voiture)
                    .method("OpenFeign")
                    .responseTimeMs(responseTime)
                    .build();
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            long responseTime = System.currentTimeMillis() - startTime;
            
            ClientCarResponse response = ClientCarResponse.builder()
                    .clientId(id)
                    .clientName(CLIENTS.getOrDefault(id, "Client " + id))
                    .voiture(null)
                    .method("OpenFeign")
                    .responseTimeMs(responseTime)
                    .build();
            
            return ResponseEntity.status(503).body(response);
        }
    }
    
    // ================================================================
    // MÉTHODE 3 : WebClient (réactif en mode synchrone)
    // ================================================================
    
    /**
     * GET /api/clients/{id}/car/webclient
     * 
     * Utilise WebClient pour appeler le Service Voiture.
     * WebClient est réactif mais utilisé ici en mode synchrone (block()).
     * 
     * Note importante :
     * WebClient est un client réactif. Le lab l'utilise en "synchrone" 
     * via block() pour comparer à armes égales. 
     * En production, il est souvent utilisé en non-bloquant.
     */
    @GetMapping("/{id}/car/webclient")
    public ResponseEntity<ClientCarResponse> getCarByWebClient(@PathVariable Long id) {
        long startTime = System.currentTimeMillis();
        
        try {
            // Appel via WebClient - API fluide et moderne
            VoitureDTO voiture = webClientService.getVoitureByClientId(id);
            
            long responseTime = System.currentTimeMillis() - startTime;
            
            ClientCarResponse response = ClientCarResponse.builder()
                    .clientId(id)
                    .clientName(CLIENTS.getOrDefault(id, "Client " + id))
                    .voiture(voiture)
                    .method("WebClient")
                    .responseTimeMs(responseTime)
                    .build();
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            long responseTime = System.currentTimeMillis() - startTime;
            
            ClientCarResponse response = ClientCarResponse.builder()
                    .clientId(id)
                    .clientName(CLIENTS.getOrDefault(id, "Client " + id))
                    .voiture(null)
                    .method("WebClient")
                    .responseTimeMs(responseTime)
                    .build();
            
            return ResponseEntity.status(503).body(response);
        }
    }
    
    // ================================================================
    // ENDPOINT DE COMPARAISON (appelle les 3 méthodes)
    // ================================================================
    
    /**
     * GET /api/clients/{id}/car/compare
     * 
     * Appelle les 3 méthodes et retourne les temps de réponse pour comparaison.
     * Utile pour une démonstration rapide.
     */
    @GetMapping("/{id}/car/compare")
    public ResponseEntity<Map<String, Object>> compareAllMethods(@PathVariable Long id) {
        Map<String, Object> results = new HashMap<>();
        
        // RestTemplate
        long startRest = System.currentTimeMillis();
        try {
            restTemplate.getForObject(SERVICE_VOITURE_URL + "/api/voitures/byClient/" + id, VoitureDTO.class);
            results.put("restTemplate_ms", System.currentTimeMillis() - startRest);
            results.put("restTemplate_status", "OK");
        } catch (Exception e) {
            results.put("restTemplate_ms", System.currentTimeMillis() - startRest);
            results.put("restTemplate_status", "ERROR: " + e.getMessage());
        }
        
        // Feign
        long startFeign = System.currentTimeMillis();
        try {
            feignClient.getVoitureByClientId(id);
            results.put("feign_ms", System.currentTimeMillis() - startFeign);
            results.put("feign_status", "OK");
        } catch (Exception e) {
            results.put("feign_ms", System.currentTimeMillis() - startFeign);
            results.put("feign_status", "ERROR: " + e.getMessage());
        }
        
        // WebClient
        long startWebClient = System.currentTimeMillis();
        try {
            webClientService.getVoitureByClientId(id);
            results.put("webClient_ms", System.currentTimeMillis() - startWebClient);
            results.put("webClient_status", "OK");
        } catch (Exception e) {
            results.put("webClient_ms", System.currentTimeMillis() - startWebClient);
            results.put("webClient_status", "ERROR: " + e.getMessage());
        }
        
        results.put("clientId", id);
        results.put("clientName", CLIENTS.getOrDefault(id, "Client " + id));
        
        return ResponseEntity.ok(results);
    }
    
    // ================================================================
    // ENDPOINTS UTILITAIRES
    // ================================================================
    
    /**
     * GET /api/clients
     * Retourne la liste des clients simulés
     */
    @GetMapping
    public ResponseEntity<Map<Long, String>> getAllClients() {
        return ResponseEntity.ok(CLIENTS);
    }
    
    /**
     * GET /api/clients/health
     * Endpoint de santé
     */
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Service Client OK - " + CLIENTS.size() + " clients");
    }
}
