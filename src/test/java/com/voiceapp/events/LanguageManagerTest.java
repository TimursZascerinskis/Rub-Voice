package com.voiceapp.events;

import org.junit.After;
import org.junit.Test;

import static org.junit.Assert.*;

public class LanguageManagerTest {

    @After
    public void resetLanguage() {
        LanguageManager.setLanguage("English");
    }

    @Test
    public void testSetEnglishLanguage() {
        LanguageManager.setLanguage("English");

        assertEquals("English", LanguageManager.getCurrentLanguage());
    }

    @Test
    public void testSetLatvianLanguage() {
        LanguageManager.setLanguage("Latviešu");

        assertEquals("Latviešu", LanguageManager.getCurrentLanguage());
    }

    @Test
    public void testGetEnglishTranslation() {
        LanguageManager.setLanguage("English");

        assertEquals("Voice Assistant",
                LanguageManager.getText("voice_assistant"));
    }

    @Test
    public void testGetLatvianTranslation() {
        LanguageManager.setLanguage("Latviešu");

        assertEquals("Balss asistents",
                LanguageManager.getText("voice_assistant"));
    }

    @Test
    public void testUnknownKeyReturnsKey() {
        LanguageManager.setLanguage("English");

        assertEquals("unknown_key",
                LanguageManager.getText("unknown_key"));
    }
}
