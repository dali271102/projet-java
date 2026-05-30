package com.hotel.repository;

import com.hotel.model.Facture;
import jakarta.persistence.EntityManager;
import java.util.List;
import java.util.Optional;

public class FactureRepository implements GenericRepository<Facture, Long> {

    @Override
    public void save(Facture f) {
        EntityManager em = HibernateUtil.getEntityManager();
        em.getTransaction().begin();
        em.persist(f);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public void update(Facture f) {
        EntityManager em = HibernateUtil.getEntityManager();
        em.getTransaction().begin();
        em.merge(f);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public void delete(Long id) {
        EntityManager em = HibernateUtil.getEntityManager();
        em.getTransaction().begin();
        Facture f = em.find(Facture.class, id);
        if (f != null) em.remove(f);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public Optional<Facture> findById(Long id) {
        EntityManager em = HibernateUtil.getEntityManager();
        Facture f = em.find(Facture.class, id);
        em.close();
        return Optional.ofNullable(f);
    }

    @Override
    public List<Facture> findAll() {
        EntityManager em = HibernateUtil.getEntityManager();
        List<Facture> list = em.createQuery("FROM Facture", Facture.class).getResultList();
        em.close();
        return list;
    }
}
