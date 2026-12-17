
package com.voiceapp.ui;

import com.voiceapp.commands.Command;
import com.voiceapp.commands.CommandManager;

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

public class CommandManagementView {

    public void show(int userId, CommandManager commandManager, Image logo) {

        Stage commandStage = new Stage();

        Label windowTitle = new Label("Manage Commands");
        windowTitle.getStyleClass().add("management-title");

        ListView<String> commandList = new ListView<>();
        commandList.getStyleClass().add("command-list");
        commandList.setMaxHeight(200);
        commandList.setMaxWidth(400);

        TextField commandNameInput = new TextField();
        commandNameInput.setPromptText("Enter command name...");
        commandNameInput.getStyleClass().add("command-input");

        TextField commandActionInput = new TextField();
        commandActionInput.setPromptText("Enter command action...");
        commandActionInput.getStyleClass().add("command-input");

        Button addCommandButton = new Button("Add Command");
        Button deleteCommandButton = new Button("Delete Command");
        Button updateCommandButton = new Button("Update Command");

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
        commandStage.setTitle("Manage Commands");
        commandStage.setScene(commandScene);
        commandStage.show();
    }
}
