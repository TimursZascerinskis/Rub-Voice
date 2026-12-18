
package com.voiceapp.commands;

import org.junit.Test;

import static org.junit.Assert.*;

public class CommandExecutorTest {

    private final CommandExecutor commandExecutor = new CommandExecutor();

    @Test
    public void testExecuteInvalidUrl() {
        Command command = new Command("test", "http://[invalid-url");

        try {
            commandExecutor.execute(command);
            fail("Expected an exception for an invalid URL");
        } catch (Exception e) {
            assertTrue(e instanceof java.net.URISyntaxException);
        }
    }

    @Test
    public void testExecuteEmptyAction() {
        Command command = new Command("test", "");

        try {
            commandExecutor.execute(command);
            fail("Expected an exception for an empty action");
        } catch (Exception e) {
            assertNotNull(e);
        }
    }
}
