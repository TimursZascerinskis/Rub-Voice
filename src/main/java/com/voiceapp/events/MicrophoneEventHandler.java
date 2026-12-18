package com.voiceapp.events;

import com.voiceapp.voice.VoiceController;

import javafx.application.Platform;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class MicrophoneEventHandler {

    private final VoiceController voiceController;
    private boolean isListening = false;

    public MicrophoneEventHandler(VoiceController voiceController) {
        this.voiceController = voiceController;
    }

    public void handleMicrophone(
        Button micButton,
        Label status,
        Label lastCommand,
        TextField commandInput,
        Button executeButton
    ) {

        if (isListening) {

            voiceController.stop();
            isListening = false;

            status.setText("Press the microphone to start");
            micButton.setText("🎤 Start");

            micButton.getStyleClass().remove("stop-button");
            micButton.getStyleClass().add("main-button");

            status.getStyleClass().remove("mic-status-inactive");
            status.getStyleClass().add("mic-status-active");
            lastCommand.setText("No commands yet");

        } else {

            try {
                voiceController.setCommandHandler(recognizedText -> {
                    Platform.runLater(() -> {
                        commandInput.setText(recognizedText);
                        executeButton.fire();
                    });
                });

                voiceController.start();
                isListening = true;

                status.setText("Listening...");
                micButton.setText("🔴 Stop");

                micButton.getStyleClass().remove("main-button");
                micButton.getStyleClass().add("stop-button");

                status.getStyleClass().remove("mic-status-active");
                status.getStyleClass().add("mic-status-inactive");
                lastCommand.setText("Waiting for voice command ...");
                
            } catch (Exception e) {
                status.setText("Error starting microphone");
                e.printStackTrace();
            }
        }   
    }
    public boolean isListening() {
        return isListening;
    }
}