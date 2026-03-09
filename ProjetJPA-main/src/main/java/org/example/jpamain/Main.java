package org.example.jpamain;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.Date;
import java.util.List;

public class Main {
    static EntityManager em;
    public static void main(String[] args){


        EntityManagerFactory emf = Persistence.createEntityManagerFactory("persistantunit");

        em=emf.createEntityManager();
        em.getTransaction().begin();

        Etudiants etu1=new Etudiants("imane","ben",new Date());

        em.persist(etu1);

      em.getTransaction().commit();

      for(Etudiants e : findAll())
          System.out.println(e);

        em.getTransaction().begin();
        Etudiants e = em.find(Etudiants.class, 1);
        System.out.println(e);
        e.setNom("imane1");
        e.setPrenom("imane2");

        em.persist(e);
        System.out.println(e);

        em.getTransaction().commit();

        for(Etudiants st  : findAll())
            System.out.println(st);

    }
    public static List<Etudiants> findAll() {
        return 	em.createQuery("select u from Etudiants u", Etudiants.class)
                .getResultList();

    }
}
