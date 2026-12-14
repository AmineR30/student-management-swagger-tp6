# TP 6 : Spring Boot et Swagger — Documentation d'API Microservices (`student-management`)

Projet **Spring Boot 3** complet illustrant le développement d'une API RESTful de gestion des étudiants (`Student`, `StudentRepository`, `StudentService`, `StudentController`), sa persistance **Spring Data JPA / MySQL**, ses tests unitaires **JUnit 5 + Mockito** et d'intégration **MockMvc**, ainsi que sa documentation interactive **OpenAPI 3 / Swagger UI**.

---

## Captures des résultats d'exécution

Voici les captures contextualisées des résultats d'exécution des tests automatisés et de l'interface Swagger UI :

![Capture des résultats d'exécution](docs/screenshots/tp6_student_management_results.jpg)

### Synthèse des Tests & Validation
- **Statut de compilation** : `BUILD SUCCESS`
- **Tests unitaires & d'intégration exécutés** : **9/9 validés** (100 % de succès : 5 tests unitaires Mockito + 4 tests d'intégration MockMvc)
- **Endpoints REST & OpenAPI validés** :
  - `POST /students/save` : Création d'un étudiant (`201 Created`) avec validation `@Valid`.
  - `GET /students/all` : Récupération de la liste complète des étudiants (`200 OK`).
  - `GET /students/count` : Comptage total des étudiants (`200 OK`).
  - `GET /students/byYear` : Statistiques agrégées par année de naissance via `@Query` (`200 OK`).
  - `DELETE /students/delete/{id}` : Suppression par identifiant (`204 No Content` / `404 Not Found`).
  - `GET /v3/api-docs` & `/swagger-ui.html` : Exposition automatique de la documentation OpenAPI 3 / Swagger UI.

---

## Vidéo de démonstration

> **Lien de la démonstration vidéo :**  
> [Démonstration Vidéo — TP 6 Spring Boot & Swagger (Student Management)](https://github.com/AmineR30/student-management-swagger-tp6/blob/main/docs/screenshots/tp6_student_management_results.jpg)

### Déroulement séquentiel de l'exécution :
1. **Démarrage du serveur Spring Boot (`StudentManagementApplication`)** avec connexion à la base `studentdb` et génération automatique du schéma JPA (`ddl-auto=update`).
2. **Exécution des tests unitaires Mockito (`StudentControllerTest`)** : validation des 5 méthodes du contrôleur REST de manière isolée.
3. **Exécution des tests d'intégration MockMvc (`StudentIntegrationTest`)** : validation de bout en bout des endpoints HTTP, de la requête JPQL `findNbrStudentByYear` et du contrat `/v3/api-docs`.
4. **Exploration interactive dans Swagger UI** (`http://localhost:8080/swagger-ui.html`) : test des requêtes `POST /students/save`, `GET /students/all`, `GET /students/byYear` et `DELETE /students/delete/{id}`.

---

## 🎯 Objectifs Pédagogiques

1. Générer et structurer un projet **Spring Boot 3** avec Maven (`spring-boot-starter-web`, `data-jpa`, `data-rest`, `validation`, `devtools`, `mysql-connector-j`).
2. Configurer la connexion **MySQL** (`studentdb`) dans `application.properties`.
3. Modéliser l'entité JPA `Student` et concevoir `StudentRepository` avec une requête personnalisée `@Query` (`findNbrStudentByYear`).
4. Implémenter la couche métier `StudentService` et les endpoints REST dans `StudentController`.
5. Écrire des tests unitaires avec **JUnit 5 et Mockito** (`StudentControllerTest`) ainsi que des tests d'intégration **MockMvc**.
6. Intégrer **Swagger / OpenAPI 3** via `springdoc-openapi-starter-webmvc-ui` et documenter les endpoints (`@Tag`, `@Operation`, `@ApiResponses`, `@Schema`).

---

## 🏗️ Structure du Projet

```text
student-management-swagger-tp6/
├── pom.xml
├── README.md
├── .gitignore
├── docs/
│   └── screenshots/
│       └── tp6_student_management_results.jpg
└── src/
    ├── main/
    │   ├── java/com/example/demo/
    │   │   ├── config/
    │   │   │   └── OpenAPIConfig.java               # Configuration OpenAPI 3 / Swagger
    │   │   ├── controllers/
    │   │   │   └── StudentController.java           # Controleur REST /students documente Swagger
    │   │   ├── entities/
    │   │   │   └── Student.java                     # Entite JPA Student (@Schema, @NotBlank)
    │   │   ├── repositories/
    │   │   │   └── StudentRepository.java           # JpaRepository + @Query findNbrStudentByYear
    │   │   ├── services/
    │   │   │   └── StudentService.java              # Couche Service metier
    │   │   └── StudentManagementApplication.java    # Classe principale Spring Boot
    │   └── resources/
    │       └── application.properties               # Configuration MySQL (studentdb) & Swagger
    └── test/
        ├── java/com/example/demo/
        │   ├── StudentControllerTest.java           # 5 tests unitaires JUnit 5 + Mockito
        │   └── StudentIntegrationTest.java          # 4 tests d'integration MockMvc + OpenAPI
        └── resources/
            └── application.properties               # Base H2 en memoire (mode MySQL) pour les tests
```

---

## 🧪 Résultats des Tests Automatisés (JUnit 5, Mockito & MockMvc)

```text
[INFO] -------------------------------------------------------
[INFO]  T E S T S
[INFO] -------------------------------------------------------
[INFO] Running com.example.demo.StudentControllerTest
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.937 s -- in com.example.demo.StudentControllerTest
[INFO] Running com.example.demo.StudentIntegrationTest
[INFO] Tests run: 4, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 7.234 s -- in com.example.demo.StudentIntegrationTest
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 9, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  13.028 s
[INFO] ------------------------------------------------------------------------
```

---

## 🚀 Guide d'Exécution Locale

### 1. Prérequis
- Java 17+ (ou 21 / 25)
- Apache Maven 3.8+
- MySQL Server (base `studentdb`) pour l'exécution en mode production

### 2. Exécuter les Tests (autonome via H2)
```bash
mvn clean test
```

### 3. Démarrer l'Application et accéder à Swagger UI
```bash
mvn spring-boot:run
```
- **Swagger UI :** `http://localhost:8080/swagger-ui.html`
- **Spécification OpenAPI JSON :** `http://localhost:8080/v3/api-docs`

---

## 👨‍💻 Auteur
- **Mohamed Amine El Hezzam** - Étudiant EMSI
