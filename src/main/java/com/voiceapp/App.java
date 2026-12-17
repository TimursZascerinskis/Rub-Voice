package com.voiceapp;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.image.Image;

import com.voiceapp.voice.VoiceController;
import com.voiceapp.ui.MainView;
import com.voiceapp.auth.LoginView;

public class App extends Application
{
    private VoiceController voiceController = new VoiceController();

    @Override
    public void start(Stage stage){
        showLoginScreen(stage);
    }
    private void showLoginScreen(Stage stage) {

        LoginView loginView = new LoginView();
        stage.setTitle("Rubi Voice - Login");
        stage.getIcons().add(new Image(getClass().getResourceAsStream("/images/logo.png")));
        stage.setScene(loginView.createScene(stage, userId -> showMainScreen(stage, userId)));
        stage.show();

    }
    private void showMainScreen(Stage stage, int userId) {
        MainView mainView = new MainView(voiceController);
        mainView.show(stage, userId);
    }
 
    public static void main( String[] args )
    {
        launch(args);
    }
} 
//mvn javafx:run

//style for switch language button
//style list in manage commands window
//sound level indicator
// check if microphone is working
//database commands
//

