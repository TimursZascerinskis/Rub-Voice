package com.voiceapp.events;

import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class LanguageEventHandler {

    public void handleLanguageChange(
        String language,
        Label title,
        Label subtitle,
        Label status,
        Label lastCommand,
        Label lastCommandTitle,
        Button micButton,
        Button manageCommandsButton,
        Button executeButton,
        TextField commandInput
    ) {

        if (language.equals("English")) {
            title.setText("RUBI VOICE APP");
            subtitle.setText("Voice Assistant");
            status.setText("Press the microphone to start");
            lastCommand.setText("No commands yet");
            lastCommandTitle.setText("LAST COMMAND");
            micButton.setText("🎤 Start");
            manageCommandsButton.setText("Manage Commands");
            executeButton.setText("Execute");
            commandInput.setPromptText("Enter a command...");

        } else if (language.equals("Latviešu")) {
            title.setText("RUBI VOICE APP");
            subtitle.setText("Balss asistents");
            status.setText("Nospiediet mikrofonu, lai sāktu");
            lastCommand.setText("Pagaidām nav komandu");
            lastCommandTitle.setText("PĒDĒJĀ KOMANDA");
            micButton.setText("🎤 Sākt");
            manageCommandsButton.setText("Pārvaldīt komandas");
            executeButton.setText("Izpildīt");
            commandInput.setPromptText("Ievadiet komandu...");
        }
    }
}