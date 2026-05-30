package com.hotel.ui.controller;

import com.hotel.model.Chambre;
import com.hotel.model.Client;
import com.hotel.model.Reservation;
import com.hotel.service.ChambreService;
import com.hotel.service.ClientService;
import com.hotel.service.ReservationService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.time.LocalDate;

public class ReservationsController {

    @FXML private TableView<Reservation> table;
    @FXML private TableColumn<Reservation, Long>   colId;
    @FXML private TableColumn<Reservation, String> colClient;
    @FXML private TableColumn<Reservation, String> colChambre;
    @FXML private TableColumn<Reservation, String> colArrivee;
    @FXML private TableColumn<Reservation, String> colDepart;
    @FXML private TableColumn<Reservation, String> colStatut;
    @FXML private TableColumn<Reservation, Double> colMontant;

    @FXML private ComboBox<Client>  cbClient;
    @FXML private ComboBox<Chambre> cbChambre;
    @FXML private DatePicker dpArrivee;
    @FXML private DatePicker dpDepart;
    @FXML private Label lblMessage;

    private final ReservationService service  = new ReservationService();
    private final ClientService clientService  = new ClientService();
    private final ChambreService chambreService = new ChambreService();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(d -> new javafx.beans.property.SimpleObjectProperty<>(d.getValue().getId()));
        colClient.setCellValueFactory(d -> new javafx.beans.property.SimpleStringProperty(
                d.getValue().getClient().getNom() + " " + d.getValue().getClient().getPrenom()));
        colChambre.setCellValueFactory(d -> new javafx.beans.property.SimpleStringProperty(
                d.getValue().getChambre().getNumero()));
        colArrivee.setCellValueFactory(d -> new javafx.beans.property.SimpleStringProperty(
                d.getValue().getDateArrivee().toString()));
        colDepart.setCellValueFactory(d -> new javafx.beans.property.SimpleStringProperty(
                d.getValue().getDateDepart().toString()));
        colStatut.setCellValueFactory(d -> new javafx.beans.property.SimpleStringProperty(d.getValue().getStatut()));
        colMontant.setCellValueFactory(d -> new javafx.beans.property.SimpleObjectProperty<>(d.getValue().getMontantTotal()));
        cbClient.setItems(FXCollections.observableArrayList(clientService.tousLesClients()));
        cbChambre.setItems(FXCollections.observableArrayList(chambreService.chambresDisponibles()));
        chargerDonnees();
    }

    private void chargerDonnees() {
        table.setItems(FXCollections.observableArrayList(service.toutesLesReservations()));
    }

    @FXML
    public void creerReservation() {
        try {
            Reservation r = new Reservation();
            r.setClient(cbClient.getValue());
            r.setChambre(cbChambre.getValue());
            r.setDateArrivee(dpArrivee.getValue());
            r.setDateDepart(dpDepart.getValue());
            service.creerReservation(r);
            lblMessage.setText("Reservation creee avec succes !");
            chargerDonnees();
        } catch (Exception e) {
            lblMessage.setText("Erreur : " + e.getMessage());
        }
    }

    @FXML
    public void annulerReservation() {
        Reservation selected = table.getSelectionModel().getSelectedItem();
        if (selected != null) {
            service.annulerReservation(selected.getId());
            lblMessage.setText("Reservation annulee.");
            chargerDonnees();
        } else {
            lblMessage.setText("Selectionnez une reservation.");
        }
    }
}
