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

import java.awt.Desktop;
import java.net.URI;
import java.sql.SQLException;
import javafx.scene.control.ListView;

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
        stage.getIcons().add(new Image(getClass().getResourceAsStream("/logo.png")));
        stage.setScene(loginView.createScene(stage, userId -> showMainScreen(stage, userId)));
        stage.show();

    }
    private void showMainScreen(Stage stage, int userId) {
        CommandManager commandManager = new CommandManager();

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
            getClass().getResourceAsStream("/logo.png"));


        Label title = new Label("RUBI VOICE APP");
        title.setStyle("-fx-font-size: 25px;  -fx-font-weight: bold; -fx-text-fill: white;");

        Label subtitle = new Label("Voice Assistant");
        subtitle.setStyle("-fx-font-size: 15px; -fx-text-fill: lightgray;");

        VBox header  = new VBox(5, title, subtitle);

        Label status = new Label("Press the microphone to start");
        status.setStyle("-fx-font-size: 13; -fx-text-fill: lightgray");

        String buttonStyle =
            "-fx-background-color: #2563EB;"+
            "-fx-text-fill: white;"+
            "-fx-font-weight: bold;"+
            "-fx-background-radius: 25px;"+
            "-fx-font-size: 16px;"+
            "-fx-padding: 15px 35px;"+
            "-fx-cursor: hand;"
        ;
        String stopStyle =
            "-fx-background-color: #DC2626;"+
            "-fx-text-fill: white;"+
            "-fx-font-weight: bold;"+
            "-fx-background-radius: 25px;"+
            "-fx-font-size: 16px;"+
            "-fx-padding: 15px 35px;"+
            "-fx-cursor: hand;"
        ;

        Button micButton = new Button("🎤 Start");
        micButton.setStyle(buttonStyle);

        TextField commandInput = new TextField();
        commandInput.setPromptText("Enter a command...");
        commandInput.setMaxWidth(300);
        commandInput.setStyle("-fx-background-color: #2f4058; -fx-text-fill: white;");

        Label lastCommand = new Label("No commands yet");
        lastCommand.setStyle("-fx-text-fill: white; -fx-font-size: 14px");

        VBox commandPanel = new VBox(10, new Label("LAST COMMAND"), lastCommand);

        commandPanel.setPadding(new Insets(20));
        commandPanel.setAlignment(Pos.CENTER);
        commandPanel.setMaxWidth(300);
        commandPanel.setStyle("-fx-background-color: #2f4058; -fx-background-radius: 15px");



        Button executeButton = new Button("Execute");
        executeButton.setStyle(buttonStyle);

        Button manageCommandsButton = new Button("Manage Commands");
        manageCommandsButton.setStyle(buttonStyle);

        manageCommandsButton.setOnAction(event -> {
            Stage commandStage = new Stage();

            Label windowTitle = new Label("Manage Commands");
            windowTitle.setStyle("-fx-font-size: 23px; -fx-font-weight: bold; -fx-text-fill: white;");

            ListView<String> commandList = new ListView<>();
            commandList.setMaxHeight(200);
            commandList.setMaxWidth(400);
            //commandList.setStyle("-fx-background-color: #2f4058");

            TextField commandNameInput = new TextField();
            commandNameInput.setPromptText("Enter command name...");
            commandNameInput.setStyle("-fx-background-color: #2f4058 ; -fx-text-fill: white;");

            TextField commandActionInput = new TextField();
            commandActionInput.setPromptText("Enter command action...");
            commandActionInput.setStyle("-fx-background-color: #2f4058; -fx-text-fill:white;");

            Button addCommandButton = new Button("Add Command");
            addCommandButton.setStyle(buttonStyle);

            Button deleteCommandButton = new Button("Delete Command");
            deleteCommandButton.setStyle(buttonStyle);

            Button updateCommandButton = new Button("Update Command");
            updateCommandButton.setStyle(buttonStyle);

            addCommandButton.setOnAction(addEvent -> {
                String name = commandNameInput.getText();
                String action = commandActionInput.getText();
                Command newCommand = new Command(name, action);

                try {
                    commandManager.addCommand(userId, newCommand);
                    commandList.getItems().add(name + " -> " + action);

                    commandNameInput.clear();
                    commandActionInput.clear();
                } catch (SQLException e) {
                    e.printStackTrace();
                }

            });

            updateCommandButton.setOnAction(updateEvent -> {
                int index = commandList.getSelectionModel().getSelectedIndex();

                if(index != -1) {
                    try {
                        Command command = commandManager.getCommands(userId).get(index);

                        command.setName(commandNameInput.getText());
                        command.setAction(commandActionInput.getText());

                        commandManager.updateCommand(command.getId(), command.getName(), command.getAction());

                        commandList.getItems().set(
                            index,
                            command.getName() + "->" + command.getAction()
                        );
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }

                }
            });

            deleteCommandButton.setOnAction(deleteEvent -> {
                int selectedIndex = commandList.getSelectionModel().getSelectedIndex();
                if (selectedIndex != -1) {
                    try {
                        int commandId = commandManager.getCommands(userId).get(selectedIndex).getId();

                        commandManager.removeCommand(commandId);
                        commandList.getItems().remove(selectedIndex);
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                }
            });

            try {
                for (Command command : commandManager.getCommands(userId)) {
                    commandList.getItems().add(command.getName() + " -> " + command.getAction());
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }


            VBox commandRoot = new VBox(
                20,
                windowTitle,
                commandList,
                commandNameInput,
                commandActionInput,
                addCommandButton,
                updateCommandButton,
                deleteCommandButton
            );
            commandRoot.setPadding(new Insets(30));
            commandRoot.setAlignment(Pos.CENTER);
            commandRoot.setStyle("-fx-background-color: #1E293B;");
            commandStage.getIcons().add(logo);

            Scene commandScene = new Scene(commandRoot, 600, 400);
            commandStage.setScene(commandScene);
            commandStage.show();
        });

        executeButton.setOnAction (event -> {
            String inputCommand = commandInput.getText().toLowerCase();
            try {
                for (Command command : commandManager.getCommands(userId)) {
                    if (command.getName().equalsIgnoreCase(inputCommand)) {
                        try{
                            if (command.getAction().startsWith("http")) {
                                Desktop.getDesktop().browse(new URI(command.getAction()));
                            } else {
                                new ProcessBuilder(command.getAction()).start();
                            }
                            status.setText("Executed command: " + command.getName());
                            lastCommand.setText(command.getName());
                        }catch(Exception e){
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
                micButton.setStyle(buttonStyle);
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
                    micButton.setStyle(stopStyle);
                    status.setStyle("-fx-text-fill: lightgray");
                    lastCommand.setText("Waiting for voice command ...");

                }catch(Exception e){
                    status.setText("Error starting microphone");
                    e.printStackTrace();
                }
            }
        });

        Label footer = new Label ("Rubi Voice = 1.0");
        footer.setStyle("-fx-text-fill: lightgray; -fx-font-size: 10px;");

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
            commandInput,
            executeButton,
            manageCommandsButton,
            status,
            commandPanel,
            footer
        );
        root.setPadding(new Insets(35));
        root.setAlignment(Pos.CENTER);
        header.setAlignment(Pos.CENTER);

        root.setStyle("-fx-background-color: #1E293B;");

        Scene scene = new Scene(root, 1000, 800);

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

