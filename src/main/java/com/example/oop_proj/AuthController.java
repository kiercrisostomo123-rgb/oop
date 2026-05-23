package com.example.oop_proj;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AuthController {

    @FXML private TextField txtUsername;
    @FXML private TextField txtRegUsername;
    @FXML private PasswordField txtPassword;
    @FXML private PasswordField txtRegPassword;

    @FXML
    private void handleLogin() {
        // Safe null-check validation to stop processing if layout injection fails
        if (txtUsername == null || txtPassword == null) {
            showAlert(Alert.AlertType.ERROR, "UI Injection Error",
                    "Login input elements could not be initialized by JavaFX. Check your FXML structure.");
            return;
        }

        String query = "SELECT * FROM users WHERE username = ? AND password = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, txtUsername.getText().trim());
            stmt.setString(2, txtPassword.getText().trim());
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                MainApp.switchScene("dashboard.fxml");
            } else {
                showAlert(Alert.AlertType.ERROR, "Login Failed", "Invalid username or password.");
            }
        } catch (Exception e) {
            System.err.println("--- DETAILED LOGIN DEBUG ERROR LOG ---");
            e.printStackTrace(); // This prints the raw structural issue down into your IntelliJ terminal
            showAlert(Alert.AlertType.ERROR, "System Error", e.getMessage());
        }
    }

    @FXML
    private void handleSignUp() {
        if (txtRegUsername == null || txtRegPassword == null) {
            showAlert(Alert.AlertType.ERROR, "UI Injection Error",
                    "Registration elements could not be initialized by JavaFX.");
            return;
        }

        String query = "INSERT INTO users (username, password) VALUES (?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, txtRegUsername.getText().trim());
            stmt.setString(2, txtRegPassword.getText().trim());
            stmt.executeUpdate();

            showAlert(Alert.AlertType.INFORMATION, "Success", "Account created successfully!");
            MainApp.switchScene("login.fxml");
        } catch (Exception e) {
            System.err.println("--- DETAILED SIGNUP DEBUG ERROR LOG ---");
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "System Error", e.getMessage());
        }
    }

    @FXML
    private void navigateToSignUp() throws IOException {
        MainApp.switchScene("signup.fxml");
    }

    @FXML
    private void navigateToLogin() throws IOException {
        MainApp.switchScene("login.fxml");
    }

    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}