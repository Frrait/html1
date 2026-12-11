
package ro.esportsarena;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class TestPersistenta {

    public static void main(String[] args) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("arenaPU");

        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            // 1. Arena
            ArenaEsports arena = new ArenaEsports(
                    "Arena Esports Iasi",
                    "Iasi, Romania"
            );
            em.persist(arena);

            // 2. Angajat
            Angajat angajat = new Angajat(
                    "Andrei Popescu",
                    "andrei@example.com",
                    "0712345678",
                    "Administrator",
                    new BigDecimal("4500"),
                    LocalDate.of(2026, 9, 1),
                    arena
            );
            em.persist(angajat);

            // 3. Calculator
            Calculator calculator = new Calculator(
                    "Gaming PC 01",
                    "Intel Core i7",
                    "RTX 4070",
                    32,
                    new BigDecimal("15"),
                    arena
            );
            em.persist(calculator);

            // 4. Echipe
            Echipa echipa1 = new Echipa(
                    "Shadow Gaming",
                    LocalDate.of(2025, 3, 10)
            );

            Echipa echipa2 = new Echipa(
                    "Phoenix Esports",
                    LocalDate.of(2025, 5, 15)
            );

            em.persist(echipa1);
            em.persist(echipa2);

            // 5. Jucatori
            Jucator jucator1 = new Jucator(
                    "Mihai Rusu",
                    "mihai@example.com",
                    "0723456789",
                    "Shadow",
                    LocalDate.now(),
                    echipa1
            );

            Jucator jucator2 = new Jucator(
                    "Vlad Ionescu",
                    "vlad@example.com",
                    "0734567890",
                    "Phoenix",
                    LocalDate.now(),
                    echipa2
            );

            em.persist(jucator1);
            em.persist(jucator2);

            // 6. Turneu
            Turneu turneu = new Turneu(
                    "Winter Esports Cup",
                    LocalDate.of(2026, 12, 15),
                    LocalDate.of(2026, 12, 20),
                    new BigDecimal("5000"),
                    arena
            );
            em.persist(turneu);

            // 7. Meci
            Meci meci = new Meci(
                    turneu,
                    echipa1,
                    echipa2,
                    LocalDateTime.of(2026, 12, 16, 15, 0),
                    null,
                    null
            );
            em.persist(meci);

            // 8. Rezervare
            Rezervare rezervare = new Rezervare(
                    jucator1,
                    calculator,
                    LocalDateTime.of(2026, 12, 10, 14, 0),
                    LocalDateTime.of(2026, 12, 10, 17, 0),
                    new BigDecimal("45")
            );
            em.persist(rezervare);

            em.getTransaction().commit();

            System.out.println(
                    "SUCCESS: Datele au fost salvate in PostgreSQL."
            );

        } catch (Exception e) {

            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }

            throw new RuntimeException(
                    "Eroare la salvarea datelor!", e
            );

        } finally {
            em.close();
            emf.close();
        }
    }
}
