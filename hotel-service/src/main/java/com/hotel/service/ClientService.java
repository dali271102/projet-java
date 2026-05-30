package com.hotel.service;

import com.hotel.model.Client;
import com.hotel.repository.ClientRepository;
import java.util.List;
import java.util.Optional;

public class ClientService {

    private final ClientRepository repo = new ClientRepository();

    public void ajouterClient(Client c) {
        if (c.getNom() == null || c.getNom().isBlank()) {
            throw new IllegalArgumentException("Le nom du client est obligatoire");
        }
        if (c.getCin() == null || c.getCin().isBlank()) {
            throw new IllegalArgumentException("Le CIN est obligatoire");
        }
        repo.save(c);
    }

    public void modifierClient(Client c) {
        repo.update(c);
    }

    public void supprimerClient(Long id) {
        repo.delete(id);
    }

    public Optional<Client> trouverParId(Long id) {
        return repo.findById(id);
    }

    public List<Client> tousLesClients() {
        return repo.findAll();
    }

    public Optional<Client> trouverParCin(String cin) {
        return repo.findByCin(cin);
    }
}
