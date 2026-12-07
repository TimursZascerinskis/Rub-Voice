package com.voiceapp.commands;
import java.util.ArrayList;

public class CommandManager {
    private ArrayList<Command> commands = new ArrayList<>();
    // CREATE
    public void addCommand(Command command) {
        commands.add(command);
    }
    // READ
    public ArrayList<Command> getCommands() {
        return commands;
    }
    // UPDATE
    public void updateCommand(Command command, String newName, String newAction) {
        command.setName(newName);
        command.setAction(newAction);
    }
    // DELETE
    public void removeCommand(Command command) {
        commands.remove(command);
    }
}