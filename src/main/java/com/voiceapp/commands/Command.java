package com.voiceapp.commands;

public class Command {
    private int id;
    private String name;
    private String action;

    public Command(String name, String action) {
        this.name = name;
        this.action = action;
    }

    public Command(int id, String name, String action) {
        this.id = id;
        this.name = name;
        this.action = action;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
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
