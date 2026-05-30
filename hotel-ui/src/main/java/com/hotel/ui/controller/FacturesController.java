package com.hotel.ui.controller;

import com.hotel.model.Facture;
import com.hotel.model.Reservation;
import com.hotel.service.FactureService;
import com.hotel.service.ReservationService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class FacturesController {

    @FXML private TableView<Facture> table;
    @FXML private TableColumn<Facture, Long>    colId;
    @FXML private TableColumn<Facture, String>  colClient;
    @FXML private TableColumn<Facture, String>  colDate;
    @FXML private TableColumn<Facture, Double>  colMontant;
    @FXML private TableColumn<Facture, Boolean> colPayee;

    @FXML private ComboBox<Reservation> cbReservation;
    @FXML private Label lblMessage;

    private final FactureService      service     = new FactureService();
    private final ReservationService  resService  = new ReservationService();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(d -> new javafx.beans.property.SimpleObjectProperty<>(d.getValue().getId()));
        colClient.setCellValueFactory(d -> new javafx.beans.property.SimpleStringProperty(
                d.getValue().getReservation().getClient().getNom()));
        colDate.setCellValueFactory(d -> new javafx.beans.property.SimpleStringProperty(
                d.getValue().getDateEmission().toString()));
        colMontant.setCellValueFactory(d -> new javafx.beans.property.SimpleObjectProperty<>(d.getValue().getMontantTTC()));
        colPayee.setCellValueFactory(d -> new javafx.beans.property.SimpleBooleanProperty(d.getValue().isPayee()).asObject());
        cbReservation.setItems(FXCollections.observableArrayList(resService.toutesLesReservations()));
        chargerDonnees();
    }

    private void chargerDonnees() {
        table.setItems(FXCollections.observableArrayList(service.toutesLesFactures()));
    }

    @FXML
    public void genererFacture() {
        try {
            Reservation r = cbReservation.getValue();
            if (r == null) { lblMessage.setText("Selectionnez une reservation."); return; }
            service.genererFacture(r);
            lblMessage.setText("Facture generee !");
            chargerDonnees();
        } catch (Exception e) {
            lblMessage.setText("Erreur : " + e.getMessage());
        }
    }

    @FXML
    public void marquerPayee() {
        Facture selected = table.getSelectionModel().getSelectedItem();
        if (selected != null) {
            service.marquerPayee(selected.getId());
            lblMessage.setText("Facture marquee comme payee.");
            chargerDonnees();
        } else {
            lblMessage.setText("Selectionnez une facture.");
        }
    }
}
