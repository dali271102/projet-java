package com.hotel.repository;

import com.hotel.model.Client;
import jakarta.persistence.EntityManager;
import java.util.List;
import java.util.Optional;

public class ClientRepository implements GenericRepository<Client, Long> {

    @Override
    public void save(Client client) {
        EntityManager em = HibernateUtil.getEntityManager();
        em.getTransaction().begin();
        em.persist(client);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public void update(Client client) {
        EntityManager em = HibernateUtil.getEntityManager();
        em.getTransaction().begin();
        em.merge(client);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public void delete(Long id) {
        EntityManager em = HibernateUtil.getEntityManager();
        em.getTransaction().begin();
        try {
            em.createQuery(
                            "DELETE FROM Facture f WHERE f.reservation.client.id = :id")
                    .setParameter("id", id)
                    .executeUpdate();

            em.createQuery(
                            "DELETE FROM Reservation r WHERE r.client.id = :id")
                    .setParameter("id", id)
                    .executeUpdate();

            Client c = em.find(Client.class, id);
            if (c != null) em.remove(c);

            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    @Override
    public Optional<Client> findById(Long id) {
        EntityManager em = HibernateUtil.getEntityManager();
        Client c = em.find(Client.class, id);
        em.close();
        return Optional.ofNullable(c);
    }

    @Override
    public List<Client> findAll() {
        EntityManager em = HibernateUtil.getEntityManager();
        List<Client> list = em.createQuery("FROM Client", Client.class).getResultList();
        em.close();
        return list;
    }

    public Optional<Client> findByCin(String cin) {
        EntityManager em = HibernateUtil.getEntityManager();
        List<Client> list = em.createQuery(
                        "FROM Client c WHERE c.cin = :cin", Client.class)
                .setParameter("cin", cin).getResultList();
        em.close();
        return list.isEmpty() ? Optional.empty() : Optional.of(list.get(0));
    }
}