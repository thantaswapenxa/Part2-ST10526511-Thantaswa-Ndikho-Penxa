/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package chatapp;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class MessageTestTest {
    
  
    
    @Test
    public void testMessageLengthSuccess() {
        assertEquals("Message ready to send.",
                Message.checkMessageLength("Hi Thantaswa"));
    }

    @Test
    public void testMessageLengthFailure() {
        String longText = "A".repeat(260);
        assertEquals("Message exceeds 250 characters by 10; please reduce the size.",
                Message.checkMessageLength(longText));
    }

    @Test
    public void testRecipientNumberSuccess() {
        Message m = new Message(1, "+27711442791", "Hi Thantaswa");
        assertEquals("Cell phone number successfully captured.", m.checkRecipientCell());
    }

    @Test
    public void testRecipientNumberFailure() {
        Message m = new Message(2, "08575972211", "Hello Lathitha, how are you doing?");
        assertEquals("Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.",
                m.checkRecipientCell());
    }

    @Test
    public void testMessageHashFormat() {
        Message m = new Message(1, "+27711442791", "Hi Lathitha");
        assertTrue(m.createMessageHash().matches("\\d{2}:1:HILATHITHA"));
    }

    @Test
    public void testMessageIDValid() {
        Message m = new Message(1, "+27123456789", "Test message");
        assertTrue(m.checkMessageID());
        assertEquals(10, m.getMessageID().length());
    }

    @Test
    public void testSentMessageOptions() {
        Message m = new Message(1, "+27123456789", "Test");
        assertEquals("Message successfully sent.", m.sendMessage(1));
        assertEquals("Press 0 to delete the message.", m.sendMessage(2));
        assertEquals("Message successfully stored", m.sendMessage(3));
    }

    @Test
    public void testReturnTotal() {
        Message m = new Message(1, "+27123456789", "Test");
        assertEquals(2, Message.returnTotalMessages(2));
    }
}