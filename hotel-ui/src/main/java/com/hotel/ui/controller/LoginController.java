package com.hotel.ui.controller;

import com.hotel.model.Utilisateur;
import com.hotel.service.UtilisateurService;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class LoginController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Label errorLabel;

    private final UtilisateurService utilisateurService = new UtilisateurService();

    @FXML
    public void handleLogin() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText().trim();

        if (username.isEmpty() || password.isEmpty()) {
            errorLabel.setText("⚠️ Veuillez remplir tous les champs !");
            return;
        }

        try {
            Utilisateur user = utilisateurService.login(username, password);
            openMainView(user);
        } catch (Exception e) {
            errorLabel.setText("❌ " + e.getMessage());
            passwordField.clear();
        }
    }

    private void openMainView(Utilisateur user) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/hotel/ui/fxml/MainView.fxml")
            );
            BorderPane root = loader.load();

            MainController mainController = loader.getController();
            mainController.initUser(user);

            Stage stage = (Stage) usernameField.getScene().getWindow();
            Scene scene = new Scene(root, 1200, 700);
            scene.getStylesheets().add(
                    getClass().getResource("/com/hotel/ui/css/style.css").toExternalForm()
            );
            stage.setScene(scene);
            stage.setTitle("🏨 Hotel Manager — " + user.getNom());
            stage.setResizable(true);
        } catch (Exception e) {
            errorLabel.setText("Erreur : " + e.getMessage());
        }
    }
}