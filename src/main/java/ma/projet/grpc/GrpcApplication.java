package ma.projet.grpc;

import ma.projet.grpc.entities.Compte;
import ma.projet.grpc.repositories.CompteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class GrpcApplication {

    public static void main(String[] args) {
        SpringApplication.run(GrpcApplication.class, args);
    }

    // Donnees de test au demarrage
    @Bean
    CommandLineRunner init(CompteRepository repo) {
        return args -> {
            Compte c1 = new Compte();
            c1.setSolde(1500);
            c1.setDateCreation("2026-12-09");
            c1.setType("COURANT");
            repo.save(c1);

            Compte c2 = new Compte();
            c2.setSolde(1000);
            c2.setDateCreation("2026-12-09");
            c2.setType("EPARGNE");
            repo.save(c2);
        };
    }
}
