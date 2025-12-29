package com.example.serviceclient.config;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

/**
 * Configuration de WebClient
 * 
 * WebClient est un client HTTP réactif (non-bloquant) introduit avec Spring WebFlux.
 * Dans ce TP, on l'utilise en mode synchrone avec block() pour comparer à armes égales.
 * 
 * En production, WebClient est souvent utilisé en mode non-bloquant pour de meilleures
 * performances avec des appels I/O-bound.
 * 
 * Avantages de WebClient :
 * - API fluide et moderne
 * - Support natif des streams réactifs
 * - Meilleure gestion des timeouts et erreurs
 * - Peut être utilisé en mode sync ou async
 */
@Configuration
public class WebClientConfig {
    
    /**
     * Bean WebClient.Builder avec Load Balancing
     * 
     * @LoadBalanced permet:
     * - Résolution du nom de service via Eureka/Consul
     * - Load balancing automatique entre instances
     */
    @Bean
    @LoadBalanced
    public WebClient.Builder webClientBuilder() {
        return WebClient.builder();
    }
}
