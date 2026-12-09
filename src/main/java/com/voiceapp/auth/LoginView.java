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
        Button registerButton = new Button("Create Account");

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
            registerButton
        );
    }

}