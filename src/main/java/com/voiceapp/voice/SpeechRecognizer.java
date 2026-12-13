package com.voiceapp.voice;
import org.vosk.Model;
import org.vosk.Recognizer;

public class SpeechRecognizer {

    private Model model;
    private Recognizer recognizer;

    public SpeechRecognizer() throws Exception {
        model = new Model("models/vosk-model-small-en-us-0.15");
        recognizer = new Recognizer(model, 16000);
    }
    public String recognize(byte[] audioData, int length){
        if(recognizer.acceptWaveForm(audioData, length)) {
            return recognizer.getResult();
        }
        return recognizer.getPartialResult();
    }
    
}
