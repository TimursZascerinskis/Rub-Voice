package com.voiceapp.auth;

import javafx.geometryInsets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class RegisterView{
    public Scene createScene(){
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

    }
}