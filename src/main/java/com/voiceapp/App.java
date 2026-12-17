package com.voiceapp;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.image.Image;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

import com.voiceapp.commands.Command;
import com.voiceapp.commands.CommandManager;
import com.voiceapp.voice.VoiceController;
import com.voiceapp.commands.CommandExecutor;
import com.voiceapp.ui.CommandManagementView;


import java.sql.SQLException;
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
        CommandManager commandManager = new CommandManager();
        CommandExecutor commandExecutor = new CommandExecutor();

        try{
            if(commandManager.getCommands(userId).isEmpty()){
                commandManager.addCommand(userId, new Command("open youtube", "https://www.youtube.com"));
                commandManager.addCommand(userId, new Command("open browser", "https://www.google.com"));
                commandManager.addCommand(userId, new Command("open notepad", "notepad"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        Image logo  = new Image(
            getClass().getResourceAsStream("/images/logo.png"));


        Label title = new Label("RUBI VOICE APP");
        title.getStyleClass().add("title");

        Label subtitle = new Label("Voice Assistant");
        subtitle.getStyleClass().add("subtitle");

        VBox header  = new VBox(5, title, subtitle);

        Label status = new Label("Press the microphone to start");
        status.getStyleClass().add("status");


        Button micButton = new Button("🎤 Start");
        micButton.getStyleClass().add("main-button");

        TextField commandInput = new TextField();
        commandInput.setPromptText("Enter a command...");
        commandInput.setMaxWidth(300);
        commandInput.getStyleClass().add("command-input");

        Label lastCommand = new Label("No commands yet");
        lastCommand.getStyleClass().add("last-command");

        VBox commandPanel = new VBox(10, new Label("LAST COMMAND"), lastCommand);

        commandPanel.setPadding(new Insets(20));
        commandPanel.setAlignment(Pos.CENTER);
        commandPanel.setMaxWidth(300);
        commandPanel.getStyleClass().add("command-panel");



        Button executeButton = new Button("Execute");
        executeButton.getStyleClass().add("main-button");

        Button manageCommandsButton = new Button("Manage Commands");
        manageCommandsButton.getStyleClass().add("main-button");

        manageCommandsButton.setOnAction(event -> {
            CommandManagementView commandView = new CommandManagementView();
            commandView.show(userId, commandManager, logo);
        });

        executeButton.setOnAction (event -> {
            String inputCommand = commandInput.getText().toLowerCase();
            try {
                for (Command command : commandManager.getCommands(userId)) {
                    if (command.getName().equalsIgnoreCase(inputCommand)) {
                        try{
                            commandExecutor.execute(command);
                            
                            status.setText("Executed command: " + command.getName());
                            lastCommand.setText(command.getName());
                        } catch (Exception e) {
                            status.setText("Could not execute command");
                            lastCommand.setText(command.getName());
                            e.printStackTrace();
                        }
                        return;
                    }
                }
            status.setText("Command not found!");
            lastCommand.setText("Last command: Not found");
            }catch (SQLException e) {
                status.setText("Database error");
                e.printStackTrace();
            }
        });



        boolean[] isListening = {false};
        micButton.setOnAction(event -> {
            if(isListening[0] == true){

                voiceController.stop();
                isListening[0] = false;

                status.setText("Press the microphone to start");
                micButton.setText("🎤 Start");
                micButton.getStyleClass().remove("stop-button");
                micButton.getStyleClass().add("main-button");
                status.setStyle("-fx-text-fill: green");
                lastCommand.setText("No commands yet");
            }else{
                try{
                    voiceController.setCommandHandler(recognizedText -> {
                        javafx.application.Platform.runLater(() -> {
                            commandInput.setText(recognizedText);
                            executeButton.fire();
                        });
                    });

                    voiceController.start();
                    isListening[0] = true;

                    status.setText("Listening...");
                    micButton.setText("🔴 Stop ");
                    micButton.getStyleClass().remove("main-button");
                    micButton.getStyleClass().add("stop-button");
                    status.setStyle("-fx-text-fill: lightgray");
                    lastCommand.setText("Waiting for voice command ...");

                }catch(Exception e){
                    status.setText("Error starting microphone");
                    e.printStackTrace();
                }
            }
        });

        Label footer = new Label ("Rubi Voice = 1.0");
        footer.getStyleClass().add("footer");

        ComboBox<String> languageSelector = new ComboBox<>();
        languageSelector.getItems().add("English");
        languageSelector.getItems().add("Latviešu");
        languageSelector.setValue("English");

        languageSelector.setOnAction(event -> {
            if(languageSelector.getValue().equals("English")){
                title.setText("RUBI VOICE APP");
                subtitle.setText("Voice Assistant");
                status.setText("Press the microphone to start");
                lastCommand.setText("No commands yet");
            }
            else if(languageSelector.getValue().equals("Latviešu")){
                title.setText("RUBI VOICE APP");
                subtitle.setText("Balss asistents");
                status.setText("Nospiediet mikrofonu, lai sāktu");
                lastCommand.setText("Pagaidām nav komandu");
            }
        });

        VBox topBar = new VBox(languageSelector);
        topBar.setAlignment(Pos.TOP_RIGHT);
        topBar.setMaxWidth(Double.MAX_VALUE);


        VBox root = new VBox(
            25,
            topBar,
            header,
            micButton,
            manageCommandsButton,
            status,
            commandPanel,
            footer
        );
        root.setPadding(new Insets(35));
        root.setAlignment(Pos.CENTER);
        header.setAlignment(Pos.CENTER);



        Scene scene = new Scene(root, 1000, 800);

        scene.getStylesheets().add(
            getClass().getResource("/css/style.css").toExternalForm()
        );

        stage.setTitle("rubi-voice");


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

//style for switch language button
//style list in manage commands window
//sound level indicator
// check if microphone is working
//database commands
//

