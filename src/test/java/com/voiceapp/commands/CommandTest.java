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
    @Test
    public void testCreateCommandWithId() {
        Command command = new Command(1, "open browser", "https://www.google.com");

        assertEquals(1, command.getId());
        assertEquals("open browser", command.getName());
        assertEquals("https://www.google.com", command.getAction());
    }
    @Test
    public void testUpdateCommand() {
        Command command = new Command(1, "open youtube", "https://www.youtube.com");

        command.setName("open github");
        command.setAction("https://github.com");
        command.setId(2);

        assertEquals(2, command.getId());
        assertEquals("open github", command.getName());
        assertEquals("https://github.com", command.getAction());
    }
    
}

//mvn test
