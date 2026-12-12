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
import javafx.scene.control.Alert;

import com.voiceapp.database.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RegisterView{
    public Scene createScene(Stage stage){
        Label title = new Label("CREATE ACCOUNT");
        title.setStyle(
            "-fx-font-size: 28px;" +
            "-fx-font-weight: bold ;" +
            "-fx-text-fill: white;"
        );
        Label subtitle = new Label("Join Rubi Voice");
        subtitle.setStyle("-fx-text-fill: lightgray;");

        TextField usernameFied = new TextField();
        usernameFied.setPromptText("Username");

        TextField emailFied = new TextField();
        emailFied.setPromptText("Email");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");

        PasswordField confirmPasswordField = new PasswordField();
        confirmPasswordField.setPromptText("Confirm Password");

        Button registerButton = new Button("Create Account");
        Button loginButton = new Button("Back to Login");

        Label statusLabel = new Label();
        statusLabel.setStyle("-fx-text-fill: white; -fx-font-size: 14px;");

        loginButton.setOnAction(event -> {
            LoginView loginView = new LoginView();
            stage.setScene(loginView.createScene(stage, userId -> {}));
        });

        registerButton.setOnAction(event -> {
            String username = usernameFied.getText().trim();
            String email = emailFied.getText().trim();
            String password = passwordField.getText();
            String confirmPassword = confirmPasswordField.getText();

            if (username.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                statusLabel.setText("Please fill in all fields.");
                statusLabel.setStyle("-fx-text-fill: #F59E0B;");
            } else if (!password.equals(confirmPassword)) {
                statusLabel.setText("Passwords do not match.");
                statusLabel.setStyle("-fx-text-fill: #EF4444;");
            } else {
                String sql = "INSERT INTO users (username, email, password) VALUES (?, ?, ?)";
                try (Connection conn = DatabaseConnection.getConnection();
                        PreparedStatement statement  = conn.prepareStatement(sql)) {
                        statement.setString(1, username);
                        statement.setString(2, email);
                        statement.setString(3, password);
                        statement.executeUpdate();
    
                        statusLabel.setText("Account created successfully!");
                        statusLabel.setStyle("-fx-text-fill: #10B981;");
    
                    } catch (SQLException e) {
                        statusLabel.setText("Error creating account: " + e.getMessage());
                        statusLabel.setStyle("-fx-text-fill: #EF4444;");
                        System.out.println("Error creating account: " + e.getMessage());
                    }
            }
        });

        String fieldStyle  =
            "-fx-background-color: #334155;" +
            "-fx-text-fill : white;" +
            "-fx-prompt-text-fill: #94A3B8;" +
            "-fx-background-radius: 8;"
        ;
        usernameFied.setStyle(fieldStyle);
        emailFied.setStyle(fieldStyle);
        passwordField.setStyle(fieldStyle);
        confirmPasswordField.setStyle(fieldStyle);

        registerButton.setMaxWidth(Double.MAX_VALUE);
        loginButton.setMaxWidth(Double.MAX_VALUE);


        registerButton.setStyle(
            "-fx-background-color: #2563EB ;" +
            "-fx-text-fill: white ;" +
            "-fx-font-weight: bold;"
        );

        loginButton.setStyle(
            "-fx-background-color: #475569 ;" +
            "-fx-text-fill: white ;"
        );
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
        layout.setStyle("-fx-background-color: #1E293B;");

        VBox root  =new VBox(layout);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #0F172A;");
        return new Scene(root, 1000, 800);
    }
}