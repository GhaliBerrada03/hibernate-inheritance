package com.example.model;

import com.example.model.joined.Developpeur;
import com.example.model.joined.Employe;
import com.example.model.joined.Manager;
import com.example.model.singletable.Moto;
import com.example.model.singletable.Vehicule;
import com.example.model.singletable.Voiture;
import com.example.model.tableperclass.Electronique;
import com.example.model.tableperclass.Livre;
import com.example.model.tableperclass.Produit;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import java.time.LocalDate;
import java.util.List;
import java.util.function.Consumer;

public class App {

    private static final String PU = "hibernate-inheritance";

    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(PU);

        try {
            System.out.println("\n===== DEMO INHERITANCE - SINGLE_TABLE =====");
            demoSingleTable(emf);

            System.out.println("\n===== DEMO INHERITANCE - JOINED =====");
            demoJoined(emf);

            System.out.println("\n===== DEMO INHERITANCE - TABLE_PER_CLASS =====");
            demoTablePerClass(emf);

        } finally {
            emf.close();
        }
    }

    // ==========================
    // Utils
    // ==========================

    private static void withEntityManager(EntityManagerFactory emf, Consumer<EntityManager> work) {
        EntityManager em = emf.createEntityManager();
        try {
            work.accept(em);
        } finally {
            em.close();
        }
    }

    private static <T> void printQuery(EntityManager em, String jpql, Class<T> type, String title) {
        System.out.println("\n" + title);
        List<T> results = em.createQuery(jpql, type).getResultList();
        results.forEach(System.out::println);
    }

    private static void safeRollback(EntityManager em) {
        if (em.getTransaction().isActive()) {
            em.getTransaction().rollback();
        }
    }

    // ==========================
    // SINGLE_TABLE
    // ==========================

    private static void demoSingleTable(EntityManagerFactory emf) {
        withEntityManager(emf, em -> {
            try {
                em.getTransaction().begin();
                System.out.println("Insertion des véhicules (SINGLE_TABLE)...");

                Vehicule v1 = new Voiture(
                        "Renault", "Clio", LocalDate.of(2020, 5, 15), 15000.0,
                        5, true, "Essence"
                );

                Vehicule v2 = new Voiture(
                        "Peugeot", "308", LocalDate.of(2019, 3, 10), 18000.0,
                        5, true, "Diesel"
                );

                Vehicule v3 = new Moto(
                        "Honda", "CBR", LocalDate.of(2021, 7, 20), 12000.0,
                        600, "Manuelle"
                );

                em.persist(v1);
                em.persist(v2);
                em.persist(v3);

                em.getTransaction().commit();
                System.out.println("OK -> Véhicules enregistrés.");

                em.clear();

                printQuery(em, "SELECT v FROM Vehicule v", Vehicule.class, "Tous les véhicules :");
                printQuery(em, "SELECT v FROM Voiture v", Voiture.class, "Toutes les voitures :");
                printQuery(em, "SELECT m FROM Moto m", Moto.class, "Toutes les motos :");

            } catch (Exception ex) {
                safeRollback(em);
                ex.printStackTrace();
            }
        });
    }

    // ==========================
    // JOINED
    // ==========================

    private static void demoJoined(EntityManagerFactory emf) {
        withEntityManager(emf, em -> {
            try {
                em.getTransaction().begin();
                System.out.println("Insertion des employés (JOINED)...");

                Employe e1 = new Developpeur(
                        "Berrada", "Ghali", "Ghali.berrada@example.com", LocalDate.of(2019, 5, 15),
                        "Java", "Backend", 5
                );

                Employe e2 = new Developpeur(
                        "Martin", "Sophie", "sophie.martin@example.com", LocalDate.of(2020, 3, 10),
                        "JavaScript", "Frontend", 3
                );

                Employe e3 = new Manager(
                        "Dubois", "Pierre", "pierre.dubois@example.com", LocalDate.of(2018, 7, 20),
                        "IT", 10, 5000.0
                );

                em.persist(e1);
                em.persist(e2);
                em.persist(e3);

                em.getTransaction().commit();
                System.out.println("OK -> Employés enregistrés.");

                em.clear();

                printQuery(em, "SELECT e FROM Employe e", Employe.class, "Tous les employés :");
                printQuery(em, "SELECT d FROM Developpeur d", Developpeur.class, "Tous les développeurs :");
                printQuery(em, "SELECT m FROM Manager m", Manager.class, "Tous les managers :");

            } catch (Exception ex) {
                safeRollback(em);
                ex.printStackTrace();
            }
        });
    }

    // ==========================
    // TABLE_PER_CLASS
    // ==========================

    private static void demoTablePerClass(EntityManagerFactory emf) {
        withEntityManager(emf, em -> {
            try {
                em.getTransaction().begin();
                System.out.println("Insertion des produits (TABLE_PER_CLASS)...");

                Produit p1 = new Livre(
                        "Le Seigneur des Anneaux", 25.99, "Un classique de fantasy",
                        "J.R.R. Tolkien", "978-2075134729", 1200, "Pocket"
                );

                Produit p2 = new Livre(
                        "Harry Potter", 19.99, "Roman fantastique pour jeunes",
                        "J.K. Rowling", "978-2070643028", 800, "Gallimard"
                );

                Produit p3 = new Electronique(
                        "Smartphone Galaxy S21", 899.99, "Smartphone haut de gamme",
                        "Samsung", "S21", 24, "Écran 6.2\", 128Go, 8Go RAM"
                );

                em.persist(p1);
                em.persist(p2);
                em.persist(p3);

                em.getTransaction().commit();
                System.out.println("OK -> Produits enregistrés.");

                em.clear();

                printQuery(em, "SELECT p FROM Produit p", Produit.class, "Tous les produits :");
                printQuery(em, "SELECT l FROM Livre l", Livre.class, "Tous les livres :");
                printQuery(em, "SELECT e FROM Electronique e", Electronique.class, "Tous les électroniques :");

            } catch (Exception ex) {
                safeRollback(em);
                ex.printStackTrace();
            }
        });
    }
}