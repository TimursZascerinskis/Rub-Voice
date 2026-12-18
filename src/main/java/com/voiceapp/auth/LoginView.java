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

import java.sql.SQLException;
import java.util.function.IntConsumer;

import com.voiceapp.sql.AuthDAO;
import com.voiceapp.events.LanguageManager;

public class LoginView{
    private final AuthDAO authDAO = new AuthDAO();

    public Scene createScene(Stage stage, IntConsumer onLoginSuccess){
        Label title = new Label("RUBI VOICE");
        title.getStyleClass().add("auth-title");

        Label subtitle = new Label(LanguageManager.getText("welcome"));
        subtitle.getStyleClass().add("auth-subtitle");

        TextField usernameFied = new TextField();
        usernameFied.setPromptText(LanguageManager.getText("username"));
        usernameFied.getStyleClass().add("auth-input");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText(LanguageManager.getText("password"));
        passwordField.getStyleClass().add("auth-input");

        Button loginButton = new Button(LanguageManager.getText("login"));
        loginButton.setMaxWidth(Double.MAX_VALUE);
        loginButton.getStyleClass().add("auth-primary-button");

        Button registerButton = new Button(LanguageManager.getText("register"));
        registerButton.setMaxWidth(Double.MAX_VALUE);
        registerButton.getStyleClass().add("auth-secondary-button");

        Label statusLabel = new Label();
        statusLabel.getStyleClass().add("auth-status");

        registerButton.setOnAction(event -> {
            RegisterView registerView = new RegisterView();
            stage.setScene(registerView.createScene(stage, onLoginSuccess));
        }); 

        loginButton.setOnAction(event -> {
            String usernameOrEmail = usernameFied.getText().trim();
            String password = passwordField.getText();
            statusLabel.getStyleClass().removeAll(
                "auth-status-warning",
                "auth-status-error",
                "auth-status-success"
            );

            if (usernameOrEmail.isEmpty() || password.isEmpty()) {
                statusLabel.setText(LanguageManager.getText("login_fill_fields"));
                statusLabel.getStyleClass().add("auth-status-warning");
                return;
            }

            try {
                int userId = authDAO.login(usernameOrEmail, password);

                if (userId != -1) {
                    statusLabel.setText(LanguageManager.getText("login_success"));
                    statusLabel.getStyleClass().add("auth-status-success");
                    onLoginSuccess.accept(userId);
                } else {
                    statusLabel.setText(LanguageManager.getText("login_invalid"));
                    statusLabel.getStyleClass().add("auth-status-error");
                }

            } catch (SQLException e) {
                e.printStackTrace();
                statusLabel.setText(LanguageManager.getText("login_error") + e.getMessage());
                statusLabel.getStyleClass().add("auth-status-error");
            }
        });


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
        layout.getStyleClass().add("auth-panel");

        VBox root = new VBox(layout);
        root.setAlignment(Pos.CENTER);
        root.getStyleClass().add("auth-root");

        Scene scene = new Scene(root, 1000, 800);

        scene.getStylesheets().add(
            getClass().getResource("/css/style.css").toExternalForm()
        );

        return scene;
    }
}