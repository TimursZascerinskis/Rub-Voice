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

import com.voiceapp.sql.AuthDAO;
import com.voiceapp.events.LanguageManager;

import java.sql.SQLException;
import java.util.function.IntConsumer;

public class RegisterView{
    private final AuthDAO authDAO = new AuthDAO();
    
    public Scene createScene(Stage stage, IntConsumer onLoginSuccess) {
        Label title = new Label(LanguageManager.getText("create_account"));
        title.getStyleClass().add("auth-title");

        Label subtitle = new Label(LanguageManager.getText("join_rubi_voice"));
        subtitle.getStyleClass().add("auth-subtitle");

        TextField usernameFied = new TextField();
        usernameFied.setPromptText(LanguageManager.getText("username"));
        usernameFied.getStyleClass().add("auth-input");

        TextField emailFied = new TextField();
        emailFied.setPromptText(LanguageManager.getText("email"));
        emailFied.getStyleClass().add("auth-input");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText(LanguageManager.getText("password"));
        passwordField.getStyleClass().add("auth-input");

        PasswordField confirmPasswordField = new PasswordField();
        confirmPasswordField.setPromptText(LanguageManager.getText("confirm_password"));
        confirmPasswordField.getStyleClass().add("auth-input");

        Button registerButton = new Button(LanguageManager.getText("register"));
        registerButton.setMaxWidth(Double.MAX_VALUE);
        registerButton.getStyleClass().add("auth-primary-button");

        Button loginButton = new Button(LanguageManager.getText("back_to_login"));
        loginButton.setMaxWidth(Double.MAX_VALUE);
        loginButton.getStyleClass().add("auth-secondary-button");

        Label statusLabel = new Label();
        statusLabel.getStyleClass().add("auth-status");

        loginButton.setOnAction(event -> {
            LoginView loginView = new LoginView();
            stage.setScene(loginView.createScene(stage, onLoginSuccess));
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
                statusLabel.setText(LanguageManager.getText("fill_all_fields"));
                statusLabel.getStyleClass().add("auth-status-warning");
            } else if (!password.equals(confirmPassword)) {
                statusLabel.setText(LanguageManager.getText("passwords_not_match"));
                statusLabel.getStyleClass().add("auth-status-error");
            } else {
                try {
                    authDAO.register(username, email, password);
                    statusLabel.setText(LanguageManager.getText("account_created"));
                    statusLabel.getStyleClass().add("auth-status-success");

                } catch (SQLException e) {
                    statusLabel.setText(LanguageManager.getText("account_creation_error") + e.getMessage());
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

        VBox root  = new VBox(layout);
        root.setAlignment(Pos.CENTER);
        root.getStyleClass().add("auth-root");


        Scene scene = new Scene(root, 1000, 800);

        scene.getStylesheets().add(
            getClass().getResource("/css/style.css").toExternalForm()
        );

        return scene;
    }
}