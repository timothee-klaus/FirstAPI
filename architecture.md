# Architecture — API de gestion de bibliothèque (Spring Boot)

📘 Résumé  
API REST Spring Boot pour gérer une bibliothèque : Livres, Lecteurs, Emprunts. Architecture modulaire avec sécurité JWT, DTOs, mappers, validation, et gestion des rôles.

---

Table des matières
- Contexte
- Vue d'ensemble & diagramme
- Structure du projet
- Couches & responsabilités
- Exemples de snippets
- Endpoints courants (exemples)
- Sécurité et Rôles
- Quick start
- Technologies
- Bonnes pratiques

---

## 🎯 Contexte
**Objectif :**

- CRUD pour Livres et Lecteurs
- Gestion des emprunts (vérification disponibilité, retour)
- Mise à jour automatique de la disponibilité
- Endpoints sécurisés par rôles (USER, ADMIN)
- Architecture maintenable et testable
  
---

## 🧭 Vue d'ensemble
**Architecture en couches (Layered) :**
Controller → Service → Repository → Database
DTOs / Mappers entre Controller et Service.

Diagramme simplifié (ASCII)
```
Client -> Controller -> Service -> Repository -> Database
           ↑
        DTOs/Mappers
```

---

## 📁 Structure du Projet
```Code
src/
└── main/
    ├── java/com/example/demo/
    │   ├── controllers/
    │   │   ├── dto/
    │   │   ├── enums/
    │   │   ├── exceptions/
    │   │   ├── mappers/
    │   │   ├── models/
    │   │   ├── repository/
    │   ├── security/
    │   │   ├── config/
    │   │   ├── jwt/
    │   │   ├── services/
    │   └── DemoApplication.java
    └── resources/
        ├── application.properties
        └── data.sql (optionnel)
```
---

## 🧱 Couches & responsabilités (résumé rapide)

- **Controller (Web)**
  - Gère les requêtes HTTP
  - Valide les entrées avec @Valid
  - Utilise des DTOs pour l’entrée/sortie
  - Retourne des ResponseEntity avec codes HTTP explicites

- **Service (Métier)**
  - Logique d'affaires (vérifier disponibilité, règles de prêt)
  - Coordonne repositories, lance exceptions métiers.
  - Contient la logique métier (ex: vérifier disponibilité)
  - Lance des exceptions personnalisées

- **Repository (Persistance)**
  - Spring Data JPA (JpaRepository)
  - Méthodes personnalisées (ex: findAllEmpruntsByLecteur_Id() à modifier quand même).
  

- **Model (Domain)**
  - Entités JPA : `Livre`, `User`, `Emprunt`
  - Relations : `@ManyToOne`, `@OneToMany`
  

- **Exception**
  - ResourceNotFoundException, LivreIndisponibleException, etc.
  - Gestion des 401/403 via AuthenticationEntryPoint et AccessDeniedHandler

- **Security (optionnel)**
  - Spring Security (Basic / JWT), configuration SecurityFilterChain, gestion utilisateurs.

---

## Exemples concis

Controller (extrait)
```java
// Exemple : controller/LivreController.java
@RestController
@RequestMapping("/api/livres")
public class LivreController {
    private final LivreService livreService;
    // ...existing code...
    @GetMapping
    public List<LivreDTO> getAll() { return livreService.findAllDTO(); }
    @PostMapping
    public ResponseEntity<LivreDTO> create(@Valid @RequestBody LivreDTO dto) {
        LivreDTO created = livreService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
    // ...existing code...
}
```

Service (extrait)
```java
// Exemple : service/EmpruntService.java
@Service
public class EmpruntService {
    // ...existing code...
    @Transactional
    public Emprunt enregistrerEmprunt(Long idLivre, Long idLecteur) {
        Livre livre = livreRepository.findById(idLivre)
            .orElseThrow(() -> new ResourceNotFoundException("Livre introuvable"));
        if (!livre.isDisponible()) {
            throw new LivreIndisponibleException("Le livre est déjà emprunté");
        }
        // ...existing code...
    }
    // ...existing code...
}
```

Repository (extrait)
```java
// Exemple : repository/LivreRepository.java
public interface LivreRepository extends JpaRepository<Livre, Long> {
    List<Livre> findByDisponibleTrue();
}
```

Model (extrait)
```java
// Exemple : model/Livre.java
@Entity
public class Livre {
    // ...existing code...
    private boolean disponible = true;
    // ...existing code...
}
```

---

## Endpoints — Exemples rapides
- GET /api/livres — liste des livres
- GET /api/livres/disponibles — livres disponibles
- POST /api/livres — créer un livre
- GET /api/lecteurs/{id}/emprunts — emprunts en cours d'un lecteur
- POST /api/emprunts — enregistrer emprunt (body: idLivre, idLecteur)
- POST /api/emprunts/{id}/retour — marquer comme retourné

---

## Quick start
1. Configurer application.properties (H2 pour dev)  
2. Lancer l'app (mvn spring-boot:run ou ./mvnw spring-boot:run)  
3. Charger seed data via resources/data.sql (optionnel)  
4. Tester avec Postman / curl sur les endpoints exposés

Exemple application.properties minimal:
```properties
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driverClassName=org.h2.Driver
spring.jpa.hibernate.ddl-auto=update
```

---

## 🧰 Technologies & outils
- Framework : Spring Boot
- Persistance : Spring Data JPA (Hibernate)
- BDD : H2 (dev), PostgreSQL (prod)
- Validation : Jakarta Validation (@Valid, @Email)
- Sécurité (optionnel) : Spring Security (Basic / JWT)
- Tests : JUnit, Mockito
- Format : JSON (Jackson)

---

## ✅ Bonnes pratiques / Notes
- Utiliser DTOs pour isoler l'API du modèle DB.
- Gérer les transactions au niveau du service.
- Centraliser les exceptions avec @ControllerAdvice.
- Couvrir la logique critique avec des tests unitaires et d'intégration.
- Prévoir des métriques/logs et une documentation (ex : OpenAPI / Swagger).

---

Si vous voulez, je peux aussi :  
- générer des snippets complets pour chaque classe (Controller/Service/Repository),  
- ajouter un fichier data.sql d'exemple, ou  
- ajouter une configuration de sécurité minimale (Basic/JWT).