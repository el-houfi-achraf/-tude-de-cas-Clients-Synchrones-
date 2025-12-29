package com.example.serviceclient.config;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

/**
 * Configuration de RestTemplate
 * 
 * RestTemplate est un client HTTP synchrone classique.
 * L'annotation @LoadBalanced active le load balancing client-side
 * et permet d'utiliser le nom du service au lieu de l'URL directe.
 * 
 * Exemple d'utilisation:
 * restTemplate.getForObject("http://SERVICE-VOITURE/api/voitures/byClient/1", Voiture.class)
 * 
 * Note: RestTemplate est considéré comme "ancien" dans les projets récents,
 * mais reste utile pour comprendre la base du HTTP synchrone.
 */
@Configuration
public class RestTemplateConfig {
    
    /**
     * Bean RestTemplate avec Load Balancing
     * 
     * @LoadBalanced permet:
     * - Résolution du nom de service via Eureka/Consul
     * - Load balancing automatique entre instances
     */
    @Bean
    @LoadBalanced
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
