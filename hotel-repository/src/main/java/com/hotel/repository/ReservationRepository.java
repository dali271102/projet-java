package com.hotel.repository;

import com.hotel.model.Reservation;
import jakarta.persistence.EntityManager;
import java.util.List;
import java.util.Optional;

public class ReservationRepository implements GenericRepository<Reservation, Long> {

    @Override
    public void save(Reservation r) {
        EntityManager em = HibernateUtil.getEntityManager();
        em.getTransaction().begin();
        em.persist(r);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public void update(Reservation r) {
        EntityManager em = HibernateUtil.getEntityManager();
        em.getTransaction().begin();
        em.merge(r);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public void delete(Long id) {
        EntityManager em = HibernateUtil.getEntityManager();
        em.getTransaction().begin();
        Reservation r = em.find(Reservation.class, id);
        if (r != null) em.remove(r);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public Optional<Reservation> findById(Long id) {
        EntityManager em = HibernateUtil.getEntityManager();
        Reservation r = em.find(Reservation.class, id);
        em.close();
        return Optional.ofNullable(r);
    }

    @Override
    public List<Reservation> findAll() {
        EntityManager em = HibernateUtil.getEntityManager();
        List<Reservation> list = em.createQuery("FROM Reservation", Reservation.class).getResultList();
        em.close();
        return list;
    }

    public List<Reservation> findByClientId(Long clientId) {
        EntityManager em = HibernateUtil.getEntityManager();
        List<Reservation> list = em.createQuery(
                "FROM Reservation r WHERE r.client.id = :id", Reservation.class)
                .setParameter("id", clientId).getResultList();
        em.close();
        return list;
    }
}
