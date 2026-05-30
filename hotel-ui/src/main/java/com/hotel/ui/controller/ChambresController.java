package com.hotel.ui.controller;

import com.hotel.model.Chambre;
import com.hotel.service.ChambreService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class ChambresController {

    @FXML private TableView<Chambre> table;
    @FXML private TableColumn<Chambre, Long>    colId;
    @FXML private TableColumn<Chambre, String>  colNumero;
    @FXML private TableColumn<Chambre, String>  colType;
    @FXML private TableColumn<Chambre, Double>  colPrix;
    @FXML private TableColumn<Chambre, Boolean> colDispo;

    @FXML private TextField tfNumero;
    @FXML private ComboBox<String> cbType;
    @FXML private TextField tfPrix;
    @FXML private TextField tfDescription;
    @FXML private Label lblMessage;

    private final ChambreService service = new ChambreService();

    @FXML
    public void initialize() {
        cbType.setItems(FXCollections.observableArrayList("Simple", "Double", "Suite"));
        colId.setCellValueFactory(d -> new javafx.beans.property.SimpleObjectProperty<>(d.getValue().getId()));
        colNumero.setCellValueFactory(d -> new javafx.beans.property.SimpleStringProperty(d.getValue().getNumero()));
        colType.setCellValueFactory(d -> new javafx.beans.property.SimpleStringProperty(d.getValue().getType()));
        colPrix.setCellValueFactory(d -> new javafx.beans.property.SimpleObjectProperty<>(d.getValue().getPrixParNuit()));
        colDispo.setCellValueFactory(d -> new javafx.beans.property.SimpleBooleanProperty(d.getValue().isDisponible()).asObject());
        chargerDonnees();
    }

    private void chargerDonnees() {
        table.setItems(FXCollections.observableArrayList(service.toutesLesChambre()));
    }

    @FXML
    public void ajouterChambre() {
        try {
            Chambre c = new Chambre();
            c.setNumero(tfNumero.getText());
            c.setType(cbType.getValue());
            c.setPrixParNuit(Double.parseDouble(tfPrix.getText()));
            c.setDescription(tfDescription.getText());
            c.setDisponible(true);
            service.ajouterChambre(c);
            lblMessage.setText("Chambre ajoutee avec succes !");
            chargerDonnees();
            viderFormulaire();
        } catch (Exception e) {
            lblMessage.setText("Erreur : " + e.getMessage());
        }
    }

    @FXML
    public void supprimerChambre() {
        Chambre selected = table.getSelectionModel().getSelectedItem();
        if (selected != null) {
            service.supprimerChambre(selected.getId());
            lblMessage.setText("Chambre supprimee.");
            chargerDonnees();
        } else {
            lblMessage.setText("Selectionnez une chambre.");
        }
    }

    private void viderFormulaire() {
        tfNumero.clear(); tfPrix.clear(); tfDescription.clear(); cbType.setValue(null);
    }
}
