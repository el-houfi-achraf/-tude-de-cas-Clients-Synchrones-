<p align="center">
  <img src="https://img.shields.io/badge/Spring%20Boot-3.2.0-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white" alt="Spring Boot"/>
  <img src="https://img.shields.io/badge/Spring%20Cloud-2023.0.0-6DB33F?style=for-the-badge&logo=spring&logoColor=white" alt="Spring Cloud"/>
  <img src="https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java"/>
  <img src="https://img.shields.io/badge/Eureka-Service%20Discovery-DC382D?style=for-the-badge&logo=netflix&logoColor=white" alt="Eureka"/>
  <img src="https://img.shields.io/badge/Consul-Service%20Discovery-F24C53?style=for-the-badge&logo=consul&logoColor=white" alt="Consul"/>
</p>

<h1 align="center">🔄 Étude de Cas : Clients Synchrones</h1>
<h3 align="center">RestTemplate vs Feign vs WebClient avec Eureka et Consul</h3>

<p align="center">
  <i>Comparaison des clients HTTP synchrones dans une architecture microservices</i>
</p>

---

## 📋 Table des Matières

- [🎯 Objectifs Pédagogiques](#-objectifs-pédagogiques)
- [🏗️ Architecture](#️-architecture)
- [📂 Structure du Projet](#-structure-du-projet)
- [🚀 Installation et Démarrage](#-installation-et-démarrage)
- [🔌 Endpoints API](#-endpoints-api)
- [📊 Tests de Performance](#-tests-de-performance)
- [🛡️ Tests de Résilience](#️-tests-de-résilience)
- [📈 Résultats et Analyse](#-résultats-et-analyse)

---
![alt text](image.png)
## 🎯 Objectifs Pédagogiques

À la fin de ce lab, vous serez capable de :

- ✅ Implémenter deux microservices communiquant de manière synchrone
- ✅ Configurer la découverte de services avec **Eureka** et **Consul**
- ✅ Implémenter 3 clients HTTP : **RestTemplate**, **Feign**, **WebClient**
- ✅ Réaliser des tests de performance (latence / débit)
- ✅ Tester la résilience (panne service, panne discovery)

---

## 🏗️ Architecture

```
┌─────────────────────────────────────────────────────────────────────────────┐
│                              CLIENT HTTP                                     │
│                         (Postman / JMeter / curl)                            │
└─────────────────────────────────────────────────────────────────────────────┘
                                      │
                                      ▼
┌─────────────────────────────────────────────────────────────────────────────┐
│                      👤 SERVICE-CLIENT (Port 8081)                          │
│                                                                              │
│   ┌─────────────────┐ ┌─────────────────┐ ┌─────────────────┐              │
│   │  RestTemplate   │ │     Feign       │ │   WebClient     │              │
│   │  /car/rest      │ │   /car/feign    │ │  /car/webclient │              │
│   └────────┬────────┘ └────────┬────────┘ └────────┬────────┘              │
│            │                   │                   │                        │
└────────────┼───────────────────┼───────────────────┼────────────────────────┘
             │                   │                   │
             └───────────────────┼───────────────────┘
                                 │
                                 ▼
┌─────────────────────────────────────────────────────────────────────────────┐
│                     🔍 SERVICE DISCOVERY                                     │
│           ┌─────────────────┐      ┌─────────────────┐                      │
│           │  Eureka :8761   │  OR  │  Consul :8500   │                      │
│           └─────────────────┘      └─────────────────┘                      │
└─────────────────────────────────────────────────────────────────────────────┘
                                 │
                                 ▼
┌─────────────────────────────────────────────────────────────────────────────┐
│                      🚗 SERVICE-VOITURE (Port 8082)                         │
│                                                                              │
│   GET /api/voitures/byClient/{clientId}                                     │
│   → Retourne la voiture associée au client                                  │
│                                                                              │
└─────────────────────────────────────────────────────────────────────────────┘
```

---

## 📂 Structure du Projet

```
TP-Clients-Synchrones/
│
├── 📁 eureka-server/              # Serveur Eureka (Discovery)
│   ├── src/main/java/
│   │   └── com/example/eurekaserver/
│   │       └── EurekaServerApplication.java
│   ├── src/main/resources/
│   │   └── application.yml
│   └── pom.xml
│
├── 📁 service-voiture/            # Microservice Voiture (Producer)
│   ├── src/main/java/
│   │   └── com/example/servicevoiture/
│   │       ├── ServiceVoitureApplication.java
│   │       ├── controllers/
│   │       │   └── VoitureController.java
│   │       ├── entities/
│   │       │   └── Voiture.java
│   │       └── repositories/
│   │           └── VoitureRepository.java
│   ├── src/main/resources/
│   │   ├── application.yml           # Config Eureka
│   │   └── application-consul.yml    # Config Consul
│   └── pom.xml
│
├── 📁 service-client/             # Microservice Client (Consumer)
│   ├── src/main/java/
│   │   └── com/example/serviceclient/
│   │       ├── ServiceClientApplication.java
│   │       ├── controllers/
│   │       │   └── ClientController.java
│   │       ├── clients/
│   │       │   ├── VoitureFeignClient.java      # Feign Client
│   │       │   └── VoitureWebClient.java        # WebClient Service
│   │       ├── config/
│   │       │   ├── RestTemplateConfig.java
│   │       │   └── WebClientConfig.java
│   │       └── dto/
│   │           └── VoitureDTO.java
│   ├── src/main/resources/
│   │   ├── application.yml           # Config Eureka
│   │   └── application-consul.yml    # Config Consul
│   └── pom.xml
│
├── 📁 jmeter-tests/               # Plans de test JMeter
│   └── test-plan.jmx
│
├── 📁 docs/                       # Documentation et résultats
│   ├── resultats-eureka.md
│   ├── resultats-consul.md
│   └── analyse-comparative.md
│
└── README.md
```

---

## 🚀 Installation et Démarrage

### Prérequis

- ☕ **Java 17** ou supérieur
- 📦 **Maven 3.6+**
- 🔍 **Consul** (optionnel, pour scénario Consul)

### Mode Eureka (Par défaut)

```bash
# 1. Démarrer Eureka Server
cd eureka-server
mvn spring-boot:run

# 2. Démarrer Service Voiture
cd service-voiture
mvn spring-boot:run

# 3. Démarrer Service Client
cd service-client
mvn spring-boot:run
```

### Mode Consul

```bash
# 1. Démarrer Consul
consul agent -dev

# 2. Démarrer Service Voiture avec profil Consul
cd service-voiture
mvn spring-boot:run -Dspring.profiles.active=consul

# 3. Démarrer Service Client avec profil Consul
cd service-client
mvn spring-boot:run -Dspring.profiles.active=consul
```

### Vérification

| Service | URL | Description |
|---------|-----|-------------|
| Eureka UI | http://localhost:8761 | Dashboard Eureka |
| Consul UI | http://localhost:8500 | Interface Consul |
| Service Voiture | http://localhost:8082 | API Voitures |
| Service Client | http://localhost:8081 | API Client (3 méthodes) |

---

## 🔌 Endpoints API

### 🚗 Service Voiture (Producer)

| Méthode | Endpoint | Description |
|---------|----------|-------------|
| `GET` | `/api/voitures` | Toutes les voitures |
| `GET` | `/api/voitures/{id}` | Voiture par ID |
| `GET` | `/api/voitures/byClient/{clientId}` | Voiture d'un client |

**Exemple de réponse :**
```json
{
  "id": 10,
  "marque": "Toyota",
  "modele": "Yaris",
  "clientId": 1
}
```

### 👤 Service Client (Consumer - 3 méthodes)

| Méthode | Endpoint | Client HTTP utilisé |
|---------|----------|---------------------|
| `GET` | `/api/clients/{id}/car/rest` | RestTemplate |
| `GET` | `/api/clients/{id}/car/feign` | OpenFeign |
| `GET` | `/api/clients/{id}/car/webclient` | WebClient (sync) |

---

## 📊 Tests de Performance

### Scénarios de charge (JMeter)

| Charge | Threads | Ramp-up | Description |
|--------|---------|---------|-------------|
| Légère | 10 | 5s | Validation fonctionnelle |
| Moyenne | 50 | 10s | Charge normale |
| Forte | 100 | 15s | Stress modéré |
| Très forte | 200 | 20s | Stress élevé |
| Extrême | 500 | 30s | Limite de capacité |

### Métriques collectées

- ⏱️ **Latence moyenne** (ms)
- 📈 **P95** (95e percentile)
- 🚀 **Débit** (requêtes/seconde)
- 💻 **CPU%** et **RAM** (MB)

---

## 🛡️ Tests de Résilience

### Scénario 1 : Panne Service Voiture
1. Lancer un test de charge (100 req/s)
2. Arrêter le Service Voiture pendant 10-20 secondes
3. Redémarrer et observer la reprise

### Scénario 2 : Panne Discovery Server
1. Services démarrés et enregistrés
2. Arrêter Eureka/Consul pendant le test
3. Observer si le cache local maintient les appels

### Scénario 3 : Panne Service Client
1. Arrêter le Service Client
2. Relancer et vérifier la re-registration

---

## 📈 Résultats et Analyse

### Tableau Comparatif - Performance

| Client | Latence (ms) | Débit (req/s) | CPU% | RAM (MB) |
|--------|--------------|---------------|------|----------|
| RestTemplate | - | - | - | - |
| Feign | - | - | - | - |
| WebClient | - | - | - | - |

### Tableau Comparatif - Simplicité

| Critère | RestTemplate | Feign | WebClient |
|---------|--------------|-------|-----------|
| Lignes de code | ~15 | ~5 | ~10 |
| Configuration | Simple | Très simple | Modérée |
| Lisibilité | Bonne | Excellente | Bonne |
| Flexibilité | Haute | Moyenne | Très haute |

---

## 🔧 Technologies Utilisées

| Technologie | Version | Rôle |
|-------------|---------|------|
| Spring Boot | 3.2.0 | Framework principal |
| Spring Cloud | 2023.0.0 | Écosystème microservices |
| Spring Cloud Netflix Eureka | - | Service Discovery |
| Spring Cloud Consul | - | Service Discovery alternatif |
| Spring Cloud OpenFeign | - | Client HTTP déclaratif |
| Spring WebFlux | - | WebClient réactif |
| Spring Cloud LoadBalancer | - | Load balancing client-side |

---

## 📝 Auteur

<p align="center">
  <strong>Achraf</strong><br>
  Étude de cas - Architecture Microservices
</p>

---

<p align="center">
  <i>🎓 Projet pédagogique - Comparaison des clients HTTP synchrones</i>
</p>
