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
    LanguageManager.setLanguage(language);

    title.setText("RUBI VOICE APP");
    subtitle.setText(LanguageManager.getText("voice_assistant"));

    status.setText(
        LanguageManager.getText(
            isListening ? "listening" : "press_microphone"
        )
    );

    micButton.setText(
        LanguageManager.getText(isListening ? "stop" : "start")
    );

    lastCommandTitle.setText(LanguageManager.getText("last_command"));
    manageCommandsButton.setText(LanguageManager.getText("manage_commands"));
    executeButton.setText(LanguageManager.getText("execute"));
    commandInput.setPromptText(LanguageManager.getText("enter_command"));
}
}