# 📊 Analyse Comparative - RestTemplate vs Feign vs WebClient

## 🎯 Objectif

Ce document présente l'analyse comparative des trois clients HTTP synchrones testés dans le cadre de cette étude de cas.

---

## 📈 Synthèse des Performances

### Tableau Récapitulatif - Latence (ms)

| Charge | RestTemplate | Feign | WebClient | Meilleur |
|--------|--------------|-------|-----------|----------|
| 10 threads | | | | |
| 50 threads | | | | |
| 100 threads | | | | |
| 200 threads | | | | |
| 500 threads | | | | |

### Tableau Récapitulatif - Débit (req/s)

| Charge | RestTemplate | Feign | WebClient | Meilleur |
|--------|--------------|-------|-----------|----------|
| 10 threads | | | | |
| 50 threads | | | | |
| 100 threads | | | | |
| 200 threads | | | | |
| 500 threads | | | | |

---

## 🔄 Comparaison Eureka vs Consul

### Impact sur la Latence

| Discovery | RestTemplate | Feign | WebClient |
|-----------|--------------|-------|-----------|
| Eureka | | | |
| Consul | | | |
| Différence | | | |

### Impact sur la Stabilité

| Critère | Eureka | Consul |
|---------|--------|--------|
| Temps d'enregistrement | | |
| Précision du health check | | |
| Comportement en cas de panne | | |
| Récupération après panne | | |

---

## 🛠️ Comparaison de la Simplicité

### Lignes de Code

| Critère | RestTemplate | Feign | WebClient |
|---------|--------------|-------|-----------|
| Configuration | ~10 lignes | ~5 lignes | ~10 lignes |
| Appel HTTP | ~5 lignes | ~1 ligne | ~5 lignes |
| Gestion erreurs | ~10 lignes | ~5 lignes | ~8 lignes |
| **Total approximatif** | ~25 lignes | ~11 lignes | ~23 lignes |

### Complexité de Maintenance

| Critère | RestTemplate | Feign | WebClient |
|---------|--------------|-------|-----------|
| Lisibilité | ⭐⭐⭐ | ⭐⭐⭐⭐⭐ | ⭐⭐⭐⭐ |
| Courbe d'apprentissage | Faible | Très faible | Moyenne |
| Flexibilité | Haute | Moyenne | Très haute |
| Debug | Facile | Moyen | Moyen |

---

## 🛡️ Comparaison de la Résilience

### Comportement en cas de panne

| Scénario | RestTemplate | Feign | WebClient |
|----------|--------------|-------|-----------|
| Panne Service Voiture | Échec immédiat | Échec immédiat | Échec immédiat |
| Panne Discovery | Utilise cache | Utilise cache | Utilise cache |
| Timeout | IOException | FeignException | WebClientException |
| Retry natif | Non | Configurable | Non (besoin Reactor) |

---

## 🏆 Conclusions

### Quelle méthode donne la meilleure latence en charge ?

> [Votre analyse ici]

### Quel débit maximal observé pour chaque méthode ?

| Méthode | Débit Max (req/s) | À quelle charge |
|---------|-------------------|-----------------|
| RestTemplate | | |
| Feign | | |
| WebClient | | |

### Quelle méthode est la plus simple à maintenir ?

> [Votre analyse ici - considérer lisibilité, effort de maintenance, documentation]

### Quel impact du discovery (Eureka vs Consul) sur latence et stabilité ?

> [Votre analyse ici]

### Que se passe-t-il pendant une panne ?

> [Votre analyse ici - décrire le comportement observé, les délais, la reprise]

---

## 📋 Recommandations

### Quand utiliser RestTemplate ?

- ✅ Projets simples et petits
- ✅ Équipes familières avec l'API classique
- ✅ Besoin de compatibilité avec anciens projets
- ❌ Projets à haute charge
- ❌ Nouveaux projets (déprécié)

### Quand utiliser Feign ?

- ✅ Microservices avec beaucoup d'appels inter-services
- ✅ Priorité à la lisibilité du code
- ✅ Équipes qui veulent réduire le boilerplate
- ❌ Besoin de contrôle fin sur les requêtes
- ❌ Logique complexe de retry/fallback

### Quand utiliser WebClient ?

- ✅ Applications réactives (WebFlux)
- ✅ Besoin de performance maximale
- ✅ Intégration avec Reactor
- ❌ Équipes non familières avec la programmation réactive
- ❌ Projets simples (overkill)

---

## 📚 Références

- [Spring RestTemplate Documentation](https://docs.spring.io/spring-framework/docs/current/javadoc-api/org/springframework/web/client/RestTemplate.html)
- [Spring Cloud OpenFeign](https://spring.io/projects/spring-cloud-openfeign)
- [Spring WebClient Documentation](https://docs.spring.io/spring-framework/docs/current/reference/html/web-reactive.html#webflux-client)
- [Netflix Eureka](https://github.com/Netflix/eureka)
- [HashiCorp Consul](https://www.consul.io/)

---

## 📝 Auteur

**Achraf**  
*Étude de cas - Architecture Microservices*
