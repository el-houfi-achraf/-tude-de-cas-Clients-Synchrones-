package com.example.servicevoiture.repositories;

import com.example.servicevoiture.entities.Voiture;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Repository en mémoire pour les voitures.
 * 
 * Utilise un ConcurrentHashMap pour la thread-safety lors des tests de charge.
 * Pas de base de données pour éviter que MySQL influe sur la latence.
 */
@Repository
public class VoitureRepository {
    
    private final ConcurrentHashMap<Long, Voiture> voitures = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong(0);
    
    /**
     * Sauvegarde une voiture en mémoire
     */
    public Voiture save(Voiture voiture) {
        if (voiture.getId() == null) {
            voiture.setId(idCounter.incrementAndGet());
        }
        voitures.put(voiture.getId(), voiture);
        return voiture;
    }
    
    /**
     * Récupère toutes les voitures
     */
    public List<Voiture> findAll() {
        return new ArrayList<>(voitures.values());
    }
    
    /**
     * Récupère une voiture par son ID
     */
    public Optional<Voiture> findById(Long id) {
        return Optional.ofNullable(voitures.get(id));
    }
    
    /**
     * Récupère les voitures d'un client
     */
    public List<Voiture> findByClientId(Long clientId) {
        return voitures.values().stream()
                .filter(v -> v.getClientId().equals(clientId))
                .toList();
    }
    
    /**
     * Récupère la première voiture d'un client
     */
    public Optional<Voiture> findFirstByClientId(Long clientId) {
        return voitures.values().stream()
                .filter(v -> v.getClientId().equals(clientId))
                .findFirst();
    }
    
    /**
     * Compte le nombre de voitures
     */
    public long count() {
        return voitures.size();
    }
    
    /**
     * Supprime toutes les voitures
     */
    public void deleteAll() {
        voitures.clear();
        idCounter.set(0);
    }
}
