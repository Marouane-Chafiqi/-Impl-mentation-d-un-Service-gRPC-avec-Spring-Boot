# TP gRPC avec Spring Boot : Gestion de comptes bancaires

## Objectif
Développer un service **gRPC** avec **Spring Boot** pour gérer des comptes bancaires (consultation, création) avec une base **H2** et **Spring Data JPA**.

## Technologies
- Java 17
- Spring Boot 3.2.5 (Web, Data JPA)
- gRPC 1.58 + Protobuf
- `grpc-server-spring-boot-starter` 3.1.0
- H2 (base en mémoire)
- BloomRPC (client de test)

## Structure du projet
```
src/main/java/ma/projet/grpc
├── controllers   → CompteServiceImpl (service gRPC)
├── entities      → Compte (entité JPA)
├── repositories  → CompteRepository
├── services      → CompteService (logique métier)
├── stubs         → classes gRPC / Protobuf
└── Grpc2Application.java
src/main/resources
├── compte.proto
└── application.properties
```

<img width="344" height="431" alt="Capture d&#39;écran 2026-12-09 100119" src="https://github.com/user-attachments/assets/9ae1ccd5-2b38-4f5d-b80d-0d7e23cf3d3a" />


## Fichier Protobuf
`compte.proto` définit : `TypeCompte` (COURANT, EPARGNE), les messages (`Compte`, `CompteRequest`, `SoldeStats`, ...) et le service `CompteService` avec les méthodes `AllComptes`, `CompteById`, `TotalSolde`, `SaveCompte`.

## Configuration (`application.properties`)
```properties
grpc.server.port=9090

spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driver-class-name=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
```

## Lancer le projet
1. Ouvrir le dossier du projet dans IntelliJ (`File > Open`, choisir le dossier contenant `pom.xml`).
2. Clic droit sur `pom.xml` > `Maven > Reload project`.
3. Exécuter `Grpc2Application`.
4. Vérifier dans la console : `gRPC Server started, listening on address: *, port: 9090`.

<img width="1280" height="662" alt="Capture d&#39;écran 2026-12-09 112641" src="https://github.com/user-attachments/assets/440458d9-1c50-48d1-82c9-da2c9ceb29eb" />
<img width="1277" height="665" alt="Capture d&#39;écran 2026-12-09 112816" src="https://github.com/user-attachments/assets/395ee6ea-61cf-4cf9-b3c4-a7192870bb14" />
<img width="1280" height="668" alt="Capture d&#39;écran 2026-12-09 112921" src="https://github.com/user-attachments/assets/a8138f05-c02f-4411-9348-3239e9d08a87" />
<img width="1272" height="666" alt="Capture d&#39;écran 2026-12-09 112957" src="https://github.com/user-attachments/assets/7be5a47f-ec69-402c-ab24-7c3db1f6afc1" />
<img width="1270" height="677" alt="Capture d&#39;écran 2026-12-09 113024" src="https://github.com/user-attachments/assets/9528be5a-5569-4a53-b58c-92d416ac2e57" />
<img width="1273" height="658" alt="Capture d&#39;écran 2026-12-09 113048" src="https://github.com/user-attachments/assets/ea2b9251-a5b2-482e-a0ec-898198b2fe62" />

