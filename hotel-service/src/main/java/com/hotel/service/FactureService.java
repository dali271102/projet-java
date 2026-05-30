package com.hotel.service;

import com.hotel.model.Facture;
import com.hotel.model.Reservation;
import com.hotel.repository.FactureRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class FactureService {

    private final FactureRepository repo = new FactureRepository();

    public Facture genererFacture(Reservation reservation) {
        Facture f = new Facture();
        f.setReservation(reservation);
        f.setDateEmission(LocalDate.now());
        f.setMontantTTC(reservation.getMontantTotal());
        f.setPayee(false);
        repo.save(f);
        return f;
    }

    public void marquerPayee(Long factureId) {
        repo.findById(factureId).ifPresent(f -> {
            f.setPayee(true);
            repo.update(f);
        });
    }

    public List<Facture> toutesLesFactures() {
        return repo.findAll();
    }

    public Optional<Facture> trouverParId(Long id) {
        return repo.findById(id);
    }
}
