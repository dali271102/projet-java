package com.hotel.repository;

import com.hotel.model.Chambre;
import jakarta.persistence.EntityManager;
import java.util.List;
import java.util.Optional;

public class ChambreRepository implements GenericRepository<Chambre, Long> {

    @Override
    public void save(Chambre chambre) {
        EntityManager em = HibernateUtil.getEntityManager();
        em.getTransaction().begin();
        em.persist(chambre);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public void update(Chambre chambre) {
        EntityManager em = HibernateUtil.getEntityManager();
        em.getTransaction().begin();
        em.merge(chambre);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public void delete(Long id) {
        EntityManager em = HibernateUtil.getEntityManager();
        em.getTransaction().begin();
        Chambre c = em.find(Chambre.class, id);
        if (c != null) em.remove(c);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public Optional<Chambre> findById(Long id) {
        EntityManager em = HibernateUtil.getEntityManager();
        Chambre c = em.find(Chambre.class, id);
        em.close();
        return Optional.ofNullable(c);
    }

    @Override
    public List<Chambre> findAll() {
        EntityManager em = HibernateUtil.getEntityManager();
        List<Chambre> list = em.createQuery("FROM Chambre", Chambre.class).getResultList();
        em.close();
        return list;
    }

    public List<Chambre> findDisponibles() {
        EntityManager em = HibernateUtil.getEntityManager();
        List<Chambre> list = em.createQuery(
                "FROM Chambre c WHERE c.disponible = true", Chambre.class).getResultList();
        em.close();
        return list;
    }
}
