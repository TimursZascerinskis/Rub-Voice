package com.voiceapp.auth;

public class LoginView{
    public Scene createScene(){
        Label title = new Label("RUBI VOICE");
        title.setStyle(
            "-fx-font-size: 30px" +
            "-fx-font-weight: bold" +
            "-fx-text-fill: white"
        );

        Label subtitle = new Label("Welcome back!");
        subtitle.setStyle("-fx-text-fill: lightgray;");

        TextField usernameFied = new TextField();
        usernameFied.setPromptText("Username or Email");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");

        Button loginButton = new Button("Login");
        Button registerButton = new Button(""Create Account)';
        '

    }

}