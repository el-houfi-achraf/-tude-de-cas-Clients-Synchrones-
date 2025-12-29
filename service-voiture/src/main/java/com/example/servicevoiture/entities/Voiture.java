package com.example.servicevoiture.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entité Voiture - stockée en mémoire (pas de BDD pour ce TP)
 * 
 * Représente une voiture avec son association client.
 * Pour un test de performance propre, une API "en mémoire" 
 * est suffisante et évite que MySQL influe sur la latence.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Voiture {
    
    private Long id;
    private String marque;
    private String modele;
    private Long clientId;
}
