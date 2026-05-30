package com.hotel.ui;

import com.hotel.model.Role;
import com.hotel.model.Utilisateur;
import com.hotel.repository.HibernateUtil;
import com.hotel.service.UtilisateurService;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        // Initialiser Hibernate
        HibernateUtil.getEntityManager();

        // Créer admin par défaut
        creerAdminParDefaut();

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/com/hotel/ui/fxml/LoginView.fxml")
        );
        StackPane root = loader.load();

        Scene scene = new Scene(root, 500, 600);
        primaryStage.setScene(scene);
        primaryStage.setTitle("🏨 Hotel Manager — Login");
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    private void creerAdminParDefaut() {
        try {
            UtilisateurService service = new UtilisateurService();
            Utilisateur admin = new Utilisateur();
            admin.setUsername("admin");
            admin.setPassword("admin123");
            admin.setNom("Administrateur");
            admin.setPrenom("Système");
            admin.setRole(Role.ADMIN);
            admin.setActif(true);
            service.creerUtilisateur(admin);
        } catch (Exception e) {
            // Admin existe déjà
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}