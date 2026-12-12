package com.voiceapp.commands;

import java.util.ArrayList;
import java.qsl.SQLException;

public class CommandManager {
    private CommandDAO commandDAO = new CommandDAO();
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

        command.setName(newName);
        command.setAction(newAction);
    }
    // DELETE
    public void removeCommand(int commandId) throws SQLException {
        commandDAO.deleteCommand(commandId);
    }
}