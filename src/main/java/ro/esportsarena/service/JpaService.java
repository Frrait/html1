
package ro.esportsarena.service;

import jakarta.persistence.*;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JpaService {

    private final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("arenaPU");

    // READ - Afisarea tuturor inregistrarilor
    public <T> List<T> findAll(Class<T> entityClass) {

        EntityManager em = emf.createEntityManager();

        try {
            return em.createQuery(
                    "SELECT e FROM " + entityClass.getSimpleName()
                            + " e ORDER BY e.id",
                    entityClass
            ).getResultList();

        } finally {
            em.close();
        }
    }

    // READ - Cautarea dupa ID
    public <T> T findById(Class<T> entityClass, Integer id) {

        EntityManager em = emf.createEntityManager();

        try {
            return em.find(entityClass, id);

        } finally {
            em.close();
        }
    }

    // CREATE si UPDATE
    public <T> T save(T entity) {

        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            T savedEntity = em.merge(entity);

            em.getTransaction().commit();

            return savedEntity;

        } catch (RuntimeException e) {

            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }

            throw e;

        } finally {
            em.close();
        }
    }

    // DELETE
    public <T> void delete(Class<T> entityClass, Integer id) {

        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            T entity = em.find(entityClass, id);

            if (entity != null) {
                em.remove(entity);
            }

            em.getTransaction().commit();

        } catch (RuntimeException e) {

            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }

            throw e;

        } finally {
            em.close();
        }

    }

    //numărăm înregistrările oricărei entități

    public <T> long count(Class<T> entityClass) {

        EntityManager em = emf.createEntityManager();

        try {

            return em.createQuery(
                    "SELECT COUNT(e) FROM "
                            + entityClass.getSimpleName() + " e",
                    Long.class
            ).getSingleResult();

        } finally {
            em.close();
        }
    }

    //Metoda de numarare

    public java.math.BigDecimal getTotalRezervari() {

        EntityManager em = emf.createEntityManager();

        try {

            java.math.BigDecimal total = em.createQuery(
                    "SELECT SUM(r.cost) FROM Rezervare r",
                    java.math.BigDecimal.class
            ).getSingleResult();

            return total == null
                    ? java.math.BigDecimal.ZERO
                    : total;

        } finally {
            em.close();
        }
    }

    @PreDestroy
    public void close() {
        emf.close();
    }
}
