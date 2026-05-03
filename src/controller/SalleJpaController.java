/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import entities.Salle;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class SalleJpaController {

    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("GestSallePU");

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Salle salle) {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            em.persist(salle);
            em.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }
    public void edit(Salle salle) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(salle);
            em.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace(); 
        } finally {
            em.close();
        }
    }
    

    
    public void destroy(Long id) { // si id est BigInteger adapte ici
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            Salle salle = em.find(Salle.class, id);
            if (salle != null) {
                em.remove(salle);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
    
    public Salle find(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Salle.class, id);
        } finally {
            em.close();
        }
    }

    public List<Salle> findAll() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
