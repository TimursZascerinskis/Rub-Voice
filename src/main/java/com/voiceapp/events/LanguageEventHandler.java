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
        Label lastCommandTitle,
        Button micButton,
        Button manageCommandsButton,
        Button executeButton,
        TextField commandInput,
        boolean isListening
    ) {
        if ("English".equals(language)) {
            title.setText("RUBI VOICE APP");
            subtitle.setText("Voice Assistant");

            status.setText(isListening ? "Listening..." : "Press the microphone to start");
            micButton.setText(isListening ? "🔴 Stop" : "🎤 Start");

            lastCommandTitle.setText("LAST COMMAND");
            manageCommandsButton.setText("Manage Commands");
            executeButton.setText("Execute");
            commandInput.setPromptText("Enter a command...");

        } else if ("Latviešu".equals(language)) {
            title.setText("RUBI VOICE APP");
            subtitle.setText("Balss asistents");

            status.setText(isListening ? "Klausās..." : "Nospiediet mikrofonu, lai sāktu");
            micButton.setText(isListening ? "🔴 Apturēt" : "🎤 Sākt");

            lastCommandTitle.setText("PĒDĒJĀ KOMANDA");
            manageCommandsButton.setText("Pārvaldīt komandas");
            executeButton.setText("Izpildīt");
            commandInput.setPromptText("Ievadiet komandu...");
        }
    }
}