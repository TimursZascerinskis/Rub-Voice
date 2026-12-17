package com.voiceapp.auth;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


import com.voiceapp.database.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RegisterView{
    public Scene createScene(Stage stage){
        Label title = new Label("CREATE ACCOUNT");
        title.getStyleClass().add("auth-title");

        Label subtitle = new Label("Join Rubi Voice");
        subtitle.getStyleClass().add("auth-subtitle");

        TextField usernameFied = new TextField();
        usernameFied.setPromptText("Username");
        usernameFied.getStyleClass().add("auth-input");

        TextField emailFied = new TextField();
        emailFied.setPromptText("Email");
        emailFied.getStyleClass().add("auth-input");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        passwordField.getStyleClass().add("auth-input");

        PasswordField confirmPasswordField = new PasswordField();
        confirmPasswordField.setPromptText("Confirm Password");
        confirmPasswordField.getStyleClass().add("auth-input");

        Button registerButton = new Button("Create Account");
        registerButton.setMaxWidth(Double.MAX_VALUE);
        registerButton.getStyleClass().add("auth-primary-button");

        Button loginButton = new Button("Back to Login");
        loginButton.setMaxWidth(Double.MAX_VALUE);
        loginButton.getStyleClass().add("auth-secondary-button");

        Label statusLabel = new Label();
        statusLabel.getStyleClass().add("auth-status");

        loginButton.setOnAction(event -> {
            LoginView loginView = new LoginView();
            stage.setScene(loginView.createScene(stage, userId -> {}));
        });

        registerButton.setOnAction(event -> {
            String username = usernameFied.getText().trim();
            String email = emailFied.getText().trim();
            String password = passwordField.getText();
            String confirmPassword = confirmPasswordField.getText();

            statusLabel.getStyleClass().removeAll(
                "auth-status-warning",
                "auth-status-error",
                "auth-status-success"
            );

            if (username.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                statusLabel.setText("Please fill in all fields.");
                statusLabel.getStyleClass().add("auth-status-warning");
            } else if (!password.equals(confirmPassword)) {
                statusLabel.setText("Passwords do not match.");
                statusLabel.getStyleClass().add("auth-status-error");
            } else {
                String sql = "INSERT INTO users (username, email, password) VALUES (?, ?, ?)";
                try (Connection conn = DatabaseConnection.getConnection();
                        PreparedStatement statement  = conn.prepareStatement(sql)) {
                        statement.setString(1, username);
                        statement.setString(2, email);
                        statement.setString(3, password);
                        statement.executeUpdate();
    
                        statusLabel.setText("Account created successfully!");
                        statusLabel.getStyleClass().add("auth-status-success");
    
                    } catch (SQLException e) {
                        statusLabel.setText("Error creating account: " + e.getMessage());
                        statusLabel.getStyleClass().add("auth-status-error");
                        System.out.println("Error creating account: " + e.getMessage());
                    }
            }
        });

        VBox layout = new VBox(
            15,
            title,
            subtitle,
            usernameFied,
            emailFied,
            passwordField,
            confirmPasswordField,
            registerButton,
            loginButton,
            statusLabel
        );

        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(40));
        layout.setMaxWidth(350);
        layout.getStyleClass().add("auth-panel");

        VBox root  =new VBox(layout);
        root.setAlignment(Pos.CENTER);
        root.getStyleClass().add("auth-root");


        Scene scene = new Scene(root, 1000, 800);

        scene.getStylesheets().add(
            getClass().getResource("/css/style.css").toExternalForm()
        );

        return scene;
    }
}