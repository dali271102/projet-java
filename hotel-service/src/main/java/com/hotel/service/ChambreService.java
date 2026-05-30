package com.hotel.service;

import com.hotel.model.Chambre;
import com.hotel.repository.ChambreRepository;
import java.util.List;
import java.util.Optional;

public class ChambreService {

    private final ChambreRepository repo = new ChambreRepository();

    public void ajouterChambre(Chambre c) {
        if (c.getNumero() == null || c.getNumero().isBlank()) {
            throw new IllegalArgumentException("Le numero de chambre est obligatoire");
        }
        repo.save(c);
    }

    public void modifierChambre(Chambre c) {
        repo.update(c);
    }

    public void supprimerChambre(Long id) {
        repo.delete(id);
    }

    public Optional<Chambre> trouverParId(Long id) {
        return repo.findById(id);
    }

    public List<Chambre> toutesLesChambre() {
        return repo.findAll();
    }

    public List<Chambre> chambresDisponibles() {
        return repo.findDisponibles();
    }

}
