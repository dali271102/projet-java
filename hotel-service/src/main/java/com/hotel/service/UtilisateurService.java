package com.hotel.service;

import com.hotel.model.Role;
import com.hotel.model.Utilisateur;
import com.hotel.repository.dao.UtilisateurDAO;
import java.util.Optional;

public class UtilisateurService {

    private final UtilisateurDAO utilisateurDAO = new UtilisateurDAO();
    private static Utilisateur currentUser = null;

    public Utilisateur login(String username, String password) {
        Optional<Utilisateur> user = utilisateurDAO.login(username, password);
        if (user.isPresent()) {
            currentUser = user.get();
            return currentUser;
        }
        throw new IllegalArgumentException("Identifiants incorrects !");
    }

    public void logout() {
        currentUser = null;
    }

    public static Utilisateur getCurrentUser() {
        return currentUser;
    }

    public boolean isAdmin() {
        return currentUser != null && currentUser.getRole() == Role.ADMIN;
    }

    public boolean isManager() {
        return currentUser != null &&
                (currentUser.getRole() == Role.MANAGER ||
                        currentUser.getRole() == Role.ADMIN);
    }

    public Utilisateur creerUtilisateur(Utilisateur u) {
        if (utilisateurDAO.findByUsername(u.getUsername()).isPresent()) {
            throw new IllegalArgumentException("Ce username existe déjà !");
        }
        return utilisateurDAO.save(u);
    }
}