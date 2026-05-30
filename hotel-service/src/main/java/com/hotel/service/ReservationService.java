package com.hotel.service;

import com.hotel.model.Chambre;
import com.hotel.model.Reservation;
import com.hotel.repository.ChambreRepository;
import com.hotel.repository.ReservationRepository;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;

public class ReservationService {

    private final ReservationRepository repo   = new ReservationRepository();
    private final ChambreRepository chambreRepo = new ChambreRepository();

    public void creerReservation(Reservation r) {
        if (r.getDateArrivee().isAfter(r.getDateDepart())) {
            throw new IllegalArgumentException("La date d'arrivee doit etre avant le depart");
        }
        long jours = ChronoUnit.DAYS.between(r.getDateArrivee(), r.getDateDepart());
        double montant = jours * r.getChambre().getPrixParNuit();
        r.setMontantTotal(montant);
        r.setStatut("CONFIRMEE");
        Chambre ch = r.getChambre();
        ch.setDisponible(false);
        chambreRepo.update(ch);
        repo.save(r);
    }

    public void annulerReservation(Long id) {
        repo.findById(id).ifPresent(r -> {
            r.setStatut("ANNULEE");
            Chambre ch = r.getChambre();
            ch.setDisponible(true);
            chambreRepo.update(ch);
            repo.update(r);
        });
    }

    public void terminerReservation(Long id) {
        repo.findById(id).ifPresent(r -> {
            r.setStatut("TERMINEE");
            Chambre ch = r.getChambre();
            ch.setDisponible(true);
            chambreRepo.update(ch);
            repo.update(r);
        });
    }

    public List<Reservation> toutesLesReservations() {
        return repo.findAll();
    }

    public Optional<Reservation> trouverParId(Long id) {
        return repo.findById(id);
    }

    public List<Reservation> reservationsParClient(Long clientId) {
        return repo.findByClientId(clientId);
    }
}
