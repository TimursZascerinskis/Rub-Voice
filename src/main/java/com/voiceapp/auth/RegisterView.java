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

    }
}