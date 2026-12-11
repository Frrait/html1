package ro.esportsarena;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Main {
    public static void main(String[] args) {
        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory("arenaPU")) {
            System.out.println("Conexiune JPA reusita. Schema a fost verificata/generata.");
        }
    }
}
