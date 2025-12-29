package com.example.servicevoiture;

import com.example.servicevoiture.entities.Voiture;
import com.example.servicevoiture.repositories.VoitureRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Bean;

/**
 * Service Voiture - Expose l'API des voitures
 * 
 * Ce microservice gère les voitures et expose des endpoints REST.
 * Pas de base de données : stockage en mémoire pour ce TP.
 * 
 * Endpoints :
 * - GET /api/voitures : toutes les voitures
 * - GET /api/voitures/{id} : voiture par ID
 * - GET /api/voitures/byClient/{clientId} : voiture d'un client
 */
@SpringBootApplication
@EnableDiscoveryClient
public class ServiceVoitureApplication {

    public static void main(String[] args) {
        SpringApplication.run(ServiceVoitureApplication.class, args);
    }

    /**
     * Initialisation des données en mémoire pour les tests.
     * Pas besoin de base de données pour ce TP.
     */
    @Bean
    CommandLineRunner initData(VoitureRepository voitureRepository) {
        return args -> {
            // Données initiales pour les tests de performance
            voitureRepository.save(new Voiture(1L, "Toyota", "Yaris", 1L));
            voitureRepository.save(new Voiture(2L, "Renault", "Clio", 1L));
            voitureRepository.save(new Voiture(3L, "Peugeot", "308", 2L));
            voitureRepository.save(new Voiture(4L, "BMW", "Serie 3", 2L));
            voitureRepository.save(new Voiture(5L, "Mercedes", "Classe A", 3L));
            voitureRepository.save(new Voiture(6L, "Audi", "A4", 3L));
            voitureRepository.save(new Voiture(7L, "Volkswagen", "Golf", 4L));
            voitureRepository.save(new Voiture(8L, "Ford", "Focus", 5L));
            voitureRepository.save(new Voiture(9L, "Honda", "Civic", 6L));
            voitureRepository.save(new Voiture(10L, "Hyundai", "i30", 7L));
            
            System.out.println("╔══════════════════════════════════════════════════════════╗");
            System.out.println("║  🚗 SERVICE VOITURE démarré sur http://localhost:8082    ║");
            System.out.println("║  📊 " + voitureRepository.count() + " voitures chargées en mémoire                   ║");
            System.out.println("╚══════════════════════════════════════════════════════════╝");
        };
    }
}
