package com.voiceapp.voice;

public class Microphone {
    private TargetDataLine microphone;

    public void start() throws Exception {
        AudioFormat format = new AudioFormat(
            16000, 
            16, 
            1, 
            true, 
            true
        );

        DataLine.Info info = new DataLine.Info(
            TargetDataLine.class, 
            format
        );

        microphone = (TargetDataLine) AudioSystem.getLine(info);
        
        microphone.open(format);
        microphone.start();
    }

    public void stop(){
        if (microphone != null) {
            microphone.stop();
            microphone.close();
        }
    }
}
