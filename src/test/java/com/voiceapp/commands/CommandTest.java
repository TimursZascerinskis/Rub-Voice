package com.voiceapp.commands;

import org.junit.Test;
import static org.junit.Assert.*;


public class CommandTest {

    @Test 
    public void testCreateCommand(){
        Command command = new Command("open youtube", "https://www.youtube.com");

        assertEquals("open youtube", command.getName());
        assertEquals("https://www.youtube.com", command.getAction());
    }
    
}
