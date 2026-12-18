package com.voiceapp.voice;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class SpeechRecognizerTest {

    private SpeechRecognizer speechRecognizer;

    @Before
    public void setUp() throws Exception {
        speechRecognizer = new SpeechRecognizer();
    }

    @After
    public void tearDown() {
        if (speechRecognizer != null) {
            speechRecognizer.close();
        }
    }

    @Test
    public void testRecognizeWithEmptyAudio() {
        byte[] audioData = new byte[0];

        String result = speechRecognizer.recognize(audioData, 0);

        assertEquals("", result);
    }
}
