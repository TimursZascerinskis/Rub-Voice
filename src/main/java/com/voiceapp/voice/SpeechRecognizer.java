package com.voiceapp.voice;
import org.vosk.Model;
import org.vosk.Recognizer;

public class SpeechRecognizer {

    private final Model model;
    private final Recognizer recognizer;

    public SpeechRecognizer() throws Exception {
        model = new Model("models/vosk-model-small-en-us-0.15");
        recognizer = new Recognizer(model, 16000);
    }
    public String recognize(byte[] audioData, int length){
        if(recognizer.acceptWaveForm(audioData, length)) {
            String result = recognizer.getResult();

            String marker =  "\"text\" : \"";
            int start = result.indexOf(marker);

            if ( start == -1){
                return "";
            }

            start += marker.length();

            int end = result.indexOf("\"", start);

            if( end == -1 ){
                return "";
            }
            return result.substring(start,end);

        }
        
        return "";

    }
    public void close() {
        recognizer.close();
        model.close();
    }
}
