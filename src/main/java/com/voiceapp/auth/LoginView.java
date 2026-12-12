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

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.function.IntConsumer;

import com.voiceapp.database.DatabaseConnection;

public class LoginView{
    public Scene createScene(Stage stage, IntConsumer onLoginSuccess){
        Label title = new Label("RUBI VOICE");
        title.setStyle(
            "-fx-font-size: 30px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: white;"
        );

        Label subtitle = new Label("Welcome back!");
        subtitle.setStyle("-fx-text-fill: lightgray;");

        TextField usernameFied = new TextField();
        usernameFied.setPromptText("Username or Email");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");

        Button loginButton = new Button("Login");
        Button registerButton = new Button("Create Account");

        Label statusLabel = new Label();
        statusLabel.setStyle("-fx-text-fill: #EF4444;");

        registerButton.setOnAction(event -> {
            RegisterView registerView = new RegisterView();
            stage.setScene(registerView.createScene(stage));
        }); 

        loginButton.setOnAction(event -> {
            String usernameOrEmail = usernameFied.getText().trim();
            String password = passwordField.getText();

            if (usernameOrEmail.isEmpty() || password.isEmpty()) {
                statusLabel.setText("Please fill in all fields.");
                return;
            }

            String sql = "SELECT id FROM users WHERE (username = ? OR email = ?) AND password = ?";

            try (Connection connection = DatabaseConnection.getConnection()) {
                PreparedStatement statement = connection.prepareStatement(sql);

                statement.setString(1, usernameOrEmail);
                statement.setString(2, usernameOrEmail);
                statement.setString(3, password);

                ResultSet result = statement.executeQuery();

                if (result.next()) {

                    int userId = result.getInt("id");
                    statusLabel.setText("Login successful!");
                    onLoginSuccess.accept(userId);
                } else {
                    statusLabel.setText("Invalid username/email or password.");
                }
            } catch (SQLException e) {
                e.printStackTrace();
                statusLabel.setText("Login error: " + e.getMessage());
                System.out.println("Login error: " + e.getMessage());
            }
        });

        loginButton.setMaxWidth(Double.MAX_VALUE);
        registerButton.setMaxWidth(Double.MAX_VALUE);

        String fieldStyle =
            "-fx-background-color: #334155;" +
            "-fx-text-fill: white;" +
            "-fx-prompt-text-fill: lightgray;" +
            "-fx-background-radius: 8 ;"
        ;

        usernameFied.setStyle(fieldStyle);
        passwordField.setStyle(fieldStyle);

        loginButton.setStyle(
            "-fx-background-color: #2563EB;" +
            "-fx-text-fill: white ;" +
            "-fx-font-weight: bold ;"
        );

        registerButton.setStyle(
            "-fx-background-color: #475569 ; " +
            "-fx-text-fill: white;"
        );

        VBox layout = new VBox(
            15,
            title,
            subtitle,
            usernameFied,
            passwordField,
            loginButton,
            registerButton,
            statusLabel
        );

        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(40));
        layout.setMaxWidth(350);
        layout.setStyle("-fx-background-color: #1E293B ;");

        VBox root = new VBox(layout);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #0F172A ;");

        return new Scene(root, 1000, 800);


    }

    
}