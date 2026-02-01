package com.jpa.nazi.JPADemo;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("PU");
        EntityManager em = emf.createEntityManager();
        
        Student s = em.find(Student.class,4);
        System.out.println(s.toString());
        
        Student s1 = new Student();
        s1.setMarks(80);
        s1.setName("Indu");
        em.getTransaction().begin();
        em.persist(s1);
        em.getTransaction().commit();
     
        
    }
}
