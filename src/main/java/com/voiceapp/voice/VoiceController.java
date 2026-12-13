package com.voiceapp.voice;

public class VoiceController {
    private Microphone microphone;
    private SpeechRecognizer speechRecognizer;
    private Thread recognitionThread;

    private volatile boolean running = false;

    public void start() throws Exception {

        if (running) {
            return;
        }

        microphone = new Microphone();
        speechRecognizer = new SpeechRecognizer();

        microphone.start();
        running = true;

        recognitionThread = new Thread(() -> {

            byte[] buffer = new byte[4096];

            while (running) {
                try {
                    int bytesRead = microphone.read(buffer);

                    if (bytesRead > 0) {
                        String result = speechRecognizer.recognize(
                            buffer,
                            bytesRead
                        );

                        // Выводим только завершённые фразы
                        if (result.contains("\"text\"")) {
                            System.out.println("Recognized: " + result);
                        }
                    }

                } catch (Exception e) {
                    if (running) {
                        e.printStackTrace();
                    }
                    break;
                }
            }

        });

        recognitionThread.setDaemon(true);
        recognitionThread.start();

        System.out.println("Voice recognition started!");
    }

    public void stop() {

        running = false;

        if (microphone != null) {
            microphone.stop();
        }

        System.out.println("Voice recognition stopped!");
    }
    
}
