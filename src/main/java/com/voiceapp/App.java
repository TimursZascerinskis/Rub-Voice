package com.voiceapp;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.image.Image;

 
public class App extends Application
{
    @Override
    public void start(Stage stage){
        Label title = new Label("RUBI VOICE APP");

        //title style something
        Label subtitle = new Label("Voice ASsistant");

        //subtitle style something
        VBox header  = new VBox(3, title, subtitle);

        StackPane root = new StackPane(header);
        Scene scene = new Scene(root, 600, 400);
        


        stage.setTitle("JavaFX Application");
        root.setStyle("-fx-background-color: #1E293B;");

        Image logo  = new Image(getClass().getResourceAsStream("/logo.png"));
        stage.getIcons().add(logo);

        stage.setScene(scene);
        stage.show();
    }
    public static void main( String[] args )
    {
        launch(args);
    }
}
//mvn javafx:run