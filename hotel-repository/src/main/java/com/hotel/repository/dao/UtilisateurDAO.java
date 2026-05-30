package com.hotel.repository.dao;

import com.hotel.model.Utilisateur;
import jakarta.persistence.EntityManager;
import java.util.Optional;

public class UtilisateurDAO extends AbstractDAO<Utilisateur, Long> {

    public UtilisateurDAO() {
        super(Utilisateur.class);
    }

    public Optional<Utilisateur> findByUsername(String username) {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery(
                            "SELECT u FROM Utilisateur u WHERE u.username = :username",
                            Utilisateur.class)
                    .setParameter("username", username)
                    .getResultStream().findFirst();
        } finally {
            em.close();
        }
    }

    public Optional<Utilisateur> login(String username, String password) {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery(
                            "SELECT u FROM Utilisateur u WHERE u.username = :username " +
                                    "AND u.password = :password AND u.actif = true",
                            Utilisateur.class)
                    .setParameter("username", username)
                    .setParameter("password", password)
                    .getResultStream().findFirst();
        } finally {
            em.close();
        }
    }
}