package com.voiceapp.voice;

import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.DataLine;
import javax.sound.sampled.TargetDataLine;

public class Microphone {
    private TargetDataLine microphone;

    public void start() throws Exception {
        AudioFormat format = new AudioFormat(
            16000,
            16,
            1,
            true,
            false
        );

        DataLine.Info info = new DataLine.Info(
            TargetDataLine.class,
            format
        );

        microphone = (TargetDataLine) AudioSystem.getLine(info);

        microphone.open(format);
        microphone.start();
        System.out.println("Microphone started successfully!");
        System.out.println("Audio format: " + format);
    }

    public void stop(){
        if (microphone != null) {
            microphone.stop();
            microphone.close();
            System.out.println("Microphone stopped!");
            microphone = null;
        }
    }

    public int read(byte[] buffer) {
        return microphone.read(buffer, 0, buffer.length);
    }
    
}
