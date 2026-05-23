package com.example.oop_proj;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MainApp extends Application {
    private static Stage primaryStage;

    @Override
    public void start(Stage stage) throws IOException {
        primaryStage = stage;
        // Make sure this file name matches your primary login layout file exactly!
        switchScene("login.fxml");
        stage.setTitle("Student Management System");
        stage.show();
    }

    public static void switchScene(String fxmlFile) throws IOException {
        // This path is relative to the location of MainApp.class in your build folder
        FXMLLoader fxmlLoader = new FXMLLoader(MainApp.class.getResource(fxmlFile));
        Parent root = fxmlLoader.load();

        if (root == null) {
            throw new IOException("FXML File not found: " + fxmlFile);
        }

        Scene scene = new Scene(root);
        primaryStage.setScene(scene);
    }

    public static void main(String[] args) {
        launch();
    }
}