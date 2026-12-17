package com.voiceapp.commands;

import java.util.ArrayList;
import java.sql.SQLException;

public class CommandManager {
    private final CommandDAO commandDAO = new CommandDAO();
    // CREATE
    public void addCommand(int userId, Command command) throws SQLException {
        commandDAO.addCommand(userId, command);
    }
    // READ
    public ArrayList<Command> getCommands(int userId) throws SQLException {
        return commandDAO.getCommands(userId);
    }
    // UPDATE
    public void updateCommand(int commandId, String newName, String newAction) throws SQLException {
        commandDAO.updateCommand(commandId, newName, newAction);
    }
    // DELETE
    public void removeCommand(int commandId) throws SQLException {
        commandDAO.deleteCommand(commandId);
    }
    //  DEFAULT COMMANDS
    public void addDefaultCommandsIfEmpty(int userId) throws SQLException {

        if (getCommands(userId).isEmpty()) {
            addCommand(userId, new Command("open youtube", "https://www.youtube.com"));
            addCommand(userId, new Command("open browser", "https://www.google.com"));
            addCommand(userId, new Command("open notepad", "notepad"));
        }
    }
}