
package com.voiceapp.ui;

import com.voiceapp.commands.Command;
import com.voiceapp.commands.CommandManager;
import com.voiceapp.events.LanguageManager;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.SQLException;
import javafx.scene.control.ComboBox;

public class CommandManagementView {

    public void show(int userId, CommandManager commandManager, Image logo) {

        Stage commandStage = new Stage();

        Label windowTitle = new Label(LanguageManager.getText("manage_commands"));
        windowTitle.getStyleClass().add("management-title");

        ComboBox<String> languageSelector = new ComboBox<>();
        languageSelector.getItems().addAll("English", "Latviešu");
        languageSelector.setValue(LanguageManager.getCurrentLanguage());

        ListView<String> commandList = new ListView<>();
        commandList.getStyleClass().add("command-list");
        commandList.setMaxHeight(200);
        commandList.setMaxWidth(400);

        TextField commandNameInput = new TextField();
        commandNameInput.setPromptText(LanguageManager.getText("enter_command_name"));
        commandNameInput.getStyleClass().add("command-input");

        TextField commandActionInput = new TextField();
        commandActionInput.setPromptText(LanguageManager.getText("enter_command_action"));
        commandActionInput.getStyleClass().add("command-input");

        Button addCommandButton = new Button(LanguageManager.getText("add_command"));
        Button deleteCommandButton = new Button(LanguageManager.getText("delete_command"));
        Button updateCommandButton = new Button(LanguageManager.getText("update_command"));

        addCommandButton.getStyleClass().add("main-button");
        deleteCommandButton.getStyleClass().add("main-button");
        updateCommandButton.getStyleClass().add("main-button");

        addCommandButton.setOnAction(event -> {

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

        updateCommandButton.setOnAction(event -> {

            int index = commandList.getSelectionModel().getSelectedIndex();

            if (index != -1) {
                try {
                    Command command = commandManager.getCommands(userId).get(index);

                    command.setName(commandNameInput.getText());
                    command.setAction(commandActionInput.getText());

                    commandManager.updateCommand(
                        command.getId(),
                        command.getName(),
                        command.getAction()
                    );

                    commandList.getItems().set(
                        index,
                        command.getName() + " -> " + command.getAction()
                    );

                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        });

        deleteCommandButton.setOnAction(event -> {

            int selectedIndex = commandList.getSelectionModel().getSelectedIndex();

            if (selectedIndex != -1) {
                try {
                    int commandId = commandManager
                        .getCommands(userId)
                        .get(selectedIndex)
                        .getId();

                    commandManager.removeCommand(commandId);

                    commandList.getItems().remove(selectedIndex);

                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        });

        try {
            for (Command command : commandManager.getCommands(userId)) {
                commandList.getItems().add(
                    command.getName() + " -> " + command.getAction()
                );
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

        Scene commandScene = new Scene(commandRoot, 600, 400);

        commandScene.getStylesheets().add(
            getClass().getResource("/css/style.css").toExternalForm()
        );

        commandStage.getIcons().add(logo);
        commandStage.setTitle(LanguageManager.getText("manage_commands"));
        commandStage.setScene(commandScene);
        commandStage.show();
    }
}
