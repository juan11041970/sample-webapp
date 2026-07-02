package com.jda.command;

import org.junit.Test;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class RemoteControlTest {

    @Test
    public void testLightOnOffCommands() {
        Light livingRoomLight = new Light();
        RemoteControl remote = new RemoteControl();

        Command turnOn = new TurnOnLightCommand(livingRoomLight);
        Command turnOff = new TurnOffLightCommand(livingRoomLight);

        // Initially light is off
        assertFalse(livingRoomLight.isOn());

        // Turn on
        remote.executeCommand(turnOn);
        assertTrue(livingRoomLight.isOn());

        // Turn off
        remote.executeCommand(turnOff);
        assertFalse(livingRoomLight.isOn());
    }

    @Test
    public void testUndoFunctionality() {
        Light kitchenLight = new Light();
        RemoteControl remote = new RemoteControl();

        Command turnOn = new TurnOnLightCommand(kitchenLight);

        // Turn on the light
        remote.executeCommand(turnOn);
        assertTrue(kitchenLight.isOn());

        // Undo the action
        remote.undoLastCommand();
        assertFalse(kitchenLight.isOn());
    }
}
