
package chatapp;

import java.security.SecureRandom;
import java.util.regex.Pattern;

public class Message {

    String checkMessageID() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    boolean printMessages() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static final int MAX_MESSAGE_LEN = 250;
    private static final String SA_PHONE_REGEX = "^\\+27[0-9]{9}$";
    private static final SecureRandom RAND = new SecureRandom();

    private final String messageID;
    private final int messageNumber;
    private final String recipient;
    private final String content;
    private final String messageHash;

    public Message(int messageNumber, String recipient, String content) {
        this.messageNumber = messageNumber;
        this.recipient = recipient;
        this.content = content;
        this.messageID = generateMessageID();
        this.messageHash = createMessageHash();
    }


    public String checkRecipientCell() {
        if (recipient!= null && Pattern.matches(SA_PHONE_REGEX, recipient)) {
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
    }

    public String createMessageHash() {
        String firstTwo = messageID.substring(0, 2);
        String[] words = content.trim().split("\\s+");
        if (words.length == 0 || words[0].isEmpty()) {
            return String.format("%s:%d:EMPTY", firstTwo, messageNumber);
        }
        String firstWord = words[0].toUpperCase();
        String lastWord = words[words.length - 1].toUpperCase();
        return String.format("%s:%d:%s%s", firstTwo, messageNumber, firstWord, lastWord);
    }

    public String sendMessage(int choice) {
        switch (choice) {
            case 1: return "Message successfully sent.";
            case 2: return "Press 0 to delete the message.";
            case 3: return "Message successfully stored";
            default: return "Invalid option.";
        }
    }


    public static int returnTotalMessages(int total) {
        return total;
    }

    public static String checkMessageLength(String text) {
        if (text == null) text = "";
        if (text.length() <= MAX_MESSAGE_LEN) {
            return "Message ready to send.";
        } else {
            int over = text.length() - MAX_MESSAGE_LEN;
            return String.format("Message exceeds 250 characters by %d; please reduce the size.", over);
        }
    }

    private String generateMessageID() {
        long num = RAND.nextLong(1_000_000_000L);
        return String.format("%010d", num);
    }

    public String getMessageID() { return messageID; }
    public int getMessageNumber() { return messageNumber; }
    public String getRecipient() { return recipient; }
    public String getContent() { return content; }
    public String getMessageHash() { return messageHash; }
}   

