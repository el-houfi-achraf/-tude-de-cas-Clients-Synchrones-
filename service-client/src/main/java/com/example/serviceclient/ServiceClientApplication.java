package com.example.serviceclient;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Service Client - Consomme l'API Voiture
 * 
 * Ce microservice démontre 3 techniques de communication HTTP synchrone :
 * - RestTemplate : client HTTP classique (synchrone)
 * - Feign : client HTTP déclaratif (interface-based)
 * - WebClient : client réactif utilisé en mode synchrone (block())
 * 
 * Endpoints exposés :
 * - GET /api/clients/{id}/car/rest      → via RestTemplate
 * - GET /api/clients/{id}/car/feign     → via Feign
 * - GET /api/clients/{id}/car/webclient → via WebClient
 */
@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients  // Active Feign clients
public class ServiceClientApplication {

    public static void main(String[] args) {
        SpringApplication.run(ServiceClientApplication.class, args);
        System.out.println("╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║  👤 SERVICE CLIENT démarré sur http://localhost:8081         ║");
        System.out.println("║                                                              ║");
        System.out.println("║  📡 Endpoints disponibles :                                  ║");
        System.out.println("║  • GET /api/clients/{id}/car/rest      (RestTemplate)        ║");
        System.out.println("║  • GET /api/clients/{id}/car/feign     (OpenFeign)           ║");
        System.out.println("║  • GET /api/clients/{id}/car/webclient (WebClient)           ║");
        System.out.println("╚══════════════════════════════════════════════════════════════╝");
    }
}
