package com.voiceapp.commands;

public class Command {
    private String name;
    private String action;

    public Command(String name, String action) {
        this.name = name;
        this.action = action;
    }
    public String getName() {
        return name;
    }
    public String getAction() {
        return action;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setAction(String action) {
        this.action = action;
    }
    
}
