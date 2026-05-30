package com.hotel.ui.controller;

import com.hotel.model.Utilisateur;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import java.io.IOException;

public class MainController {

    @FXML private StackPane contentArea;
    @FXML private Label statusBar;
    @FXML private Label userLabel;
    @FXML private Label pageTitle;

    @FXML
    public void showChambres() {
        if (pageTitle != null) pageTitle.setText("🛏️ Gestion des Chambres");
        loadView("/com/hotel/ui/fxml/ChambresView.fxml");
    }

    @FXML
    public void showClients() {
        if (pageTitle != null) pageTitle.setText("👤 Gestion des Clients");
        loadView("/com/hotel/ui/fxml/ClientsView.fxml");
    }

    @FXML
    public void showReservations() {
        if (pageTitle != null) pageTitle.setText("📅 Gestion des Réservations");
        loadView("/com/hotel/ui/fxml/ReservationsView.fxml");
    }

    @FXML
    public void showFactures() {
        if (pageTitle != null) pageTitle.setText("💰 Gestion des Factures");
        loadView("/com/hotel/ui/fxml/FacturesView.fxml");
    }

    @FXML
    public void logout() {
        try {
            Stage stage = (Stage) contentArea.getScene().getWindow();
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/hotel/ui/fxml/LoginView.fxml")
            );
            Scene scene = new Scene(loader.load(), 500, 600);
            stage.setScene(scene);
            stage.setTitle("🏨 Hotel Manager — Login");
            stage.setResizable(false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadView(String fxmlPath) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Node view = loader.load();
            contentArea.getChildren().setAll(view);
        } catch (IOException e) {
            e.printStackTrace();
            if (statusBar != null)
                statusBar.setText("❌ Erreur chargement vue !");
        }
    }

    public void initUser(Utilisateur user) {
        if (statusBar != null)
            statusBar.setText("✅ Connecté : " + user.getNom() + " | Rôle : " + user.getRole());
        if (userLabel != null)
            userLabel.setText("👤 " + user.getNom() + " " + user.getPrenom());
    }
}