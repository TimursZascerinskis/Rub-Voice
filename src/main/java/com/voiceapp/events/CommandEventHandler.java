package com.voiceapp.events;

import com.voiceapp.commands.Command;
import com.voiceapp.commands.CommandManager;
import com.voiceapp.commands.CommandExecutor;

import javafx.scene.control.Label;
import java.sql.SQLException;

public class CommandEventHandler {

    private final CommandManager commandManager = new CommandManager();
    private final CommandExecutor commandExecutor = new CommandExecutor();

    public void executeCommand(
        String inputCommand,
        int userId,
        Label status,
        Label lastCommand
    ) {
        try {
            for (Command command : commandManager.getCommands(userId)) {
                if (command.getName().equalsIgnoreCase(inputCommand)) {
                    try {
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
            
        } catch (SQLException e) {
            status.setText("Database error");
            e.printStackTrace();
        }
    }
}