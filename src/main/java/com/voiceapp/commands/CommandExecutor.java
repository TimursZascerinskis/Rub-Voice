package com.voiceapp.commands;

import java.awt.Desktop;
import java.net.URI;

public class CommandExecutor {

    public void execute(Command command) throws Exception {

        String action = command.getAction();

        if (action.startsWith("http")) {
            Desktop.getDesktop().browse(new URI(action));
        } else {
            new ProcessBuilder(action).start();
        }
    }
}
