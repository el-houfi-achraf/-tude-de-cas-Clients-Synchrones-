# 📊 Résultats des Tests - Mode Eureka

## Configuration du Test

| Paramètre | Valeur |
|-----------|--------|
| **Discovery Server** | Eureka (localhost:8761) |
| **Service Voiture** | localhost:8082 |
| **Service Client** | localhost:8081 |
| **Délai simulé** | 20ms |
| **Date du test** | [À remplir] |
| **Machine** | [Spécifications à remplir] |

---

## 📈 Tests de Performance

### Test 1 : Charge Légère (10 threads)

| Client HTTP | Latence Moyenne (ms) | P95 (ms) | Débit (req/s) | Erreurs (%) |
|-------------|---------------------|----------|---------------|-------------|
| RestTemplate | | | | |
| Feign | | | | |
| WebClient | | | | |

### Test 2 : Charge Moyenne (50 threads)

| Client HTTP | Latence Moyenne (ms) | P95 (ms) | Débit (req/s) | Erreurs (%) |
|-------------|---------------------|----------|---------------|-------------|
| RestTemplate | | | | |
| Feign | | | | |
| WebClient | | | | |

### Test 3 : Charge Forte (100 threads)

| Client HTTP | Latence Moyenne (ms) | P95 (ms) | Débit (req/s) | Erreurs (%) |
|-------------|---------------------|----------|---------------|-------------|
| RestTemplate | | | | |
| Feign | | | | |
| WebClient | | | | |

### Test 4 : Charge Très Forte (200 threads)

| Client HTTP | Latence Moyenne (ms) | P95 (ms) | Débit (req/s) | Erreurs (%) |
|-------------|---------------------|----------|---------------|-------------|
| RestTemplate | | | | |
| Feign | | | | |
| WebClient | | | | |

### Test 5 : Charge Extrême (500 threads)

| Client HTTP | Latence Moyenne (ms) | P95 (ms) | Débit (req/s) | Erreurs (%) |
|-------------|---------------------|----------|---------------|-------------|
| RestTemplate | | | | |
| Feign | | | | |
| WebClient | | | | |

---

## 💻 Consommation de Ressources

### Pendant le test à 100 threads

| Service | CPU (%) | RAM (MB) |
|---------|---------|----------|
| Eureka Server | | |
| Service Voiture | | |
| Service Client | | |

### Pendant le test à 200 threads

| Service | CPU (%) | RAM (MB) |
|---------|---------|----------|
| Eureka Server | | |
| Service Voiture | | |
| Service Client | | |

---

## 🛡️ Tests de Résilience

### Scénario 1 : Panne Service Voiture

| Métrique | RestTemplate | Feign | WebClient |
|----------|--------------|-------|-----------|
| Temps avant détection (s) | | | |
| Taux d'erreur pendant panne (%) | | | |
| Temps de reprise (s) | | | |
| Comportement observé | | | |

### Scénario 2 : Panne Eureka Server

| Métrique | Valeur |
|----------|--------|
| Cache local actif ? | Oui / Non |
| Durée du cache | |
| Appels réussis après panne | |
| Comportement observé | |

---

## 📝 Observations

### Points forts observés

1. 
2. 
3. 

### Points d'amélioration identifiés

1. 
2. 
3. 

---

## 📎 Captures d'écran

- [ ] Dashboard Eureka avec services enregistrés
- [ ] Résultats JMeter Summary Report
- [ ] Graphiques de performance
- [ ] Task Manager pendant les tests
