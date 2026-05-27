
package chatapp;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
 
 
    private static User registeredUser;
    private static final Login loginSystem = new Login();
    private static final Scanner input = new Scanner(System.in);
    private static boolean isLoggedIn = false;
    private static final ArrayList<Message> sentMessages = new ArrayList<>();
    private static int totalMessages = 0;

    public static void main(String[] args) {
        System.out.println("=== QUICKCHAT APPLICATION ===");

        System.out.println("\n--- REGISTER NEW ACCOUNT ---");
        System.out.print("Enter First Name: ");
        String fName = input.nextLine().trim();

        System.out.print("Enter Last Name: ");
        String lName = input.nextLine().trim();

        System.out.print("Enter Username (max 5 chars, must include _): ");
        String uname = input.nextLine().trim();

        System.out.print("Enter Password (>=8, 1 uppercase, 1 number, 1 special): ");
        String pass = input.nextLine().trim();

        System.out.print("Enter SA Cell Number (+27XXXXXXXXX): ");
        String phone = input.nextLine().trim();

        String regResult = loginSystem.registerUser(uname, pass, phone);
        System.out.println(regResult);
        if (!regResult.equals("User registered successfully.")) {
            input.close();
            return;
        }

        registeredUser = new User(uname, pass, phone, fName, lName);

        System.out.println("\n--- LOGIN ---");
        System.out.print("Username: ");
        String loginUser = input.nextLine().trim();
        System.out.print("Password: ");
        String loginPass = input.nextLine().trim();

        boolean loginSuccess = loginSystem.loginUser(registeredUser, loginUser, loginPass);
        System.out.println(loginSystem.returnLoginStatus(loginSuccess, registeredUser));
        if (!loginSuccess) {
            input.close();
            return;
        }
        isLoggedIn = true;

        System.out.println("\nWelcome to QuickChat.");
        System.out.print("How many messages do you want to send? ");
        int messageLimit = Integer.parseInt(input.nextLine().trim());
        int messageCounter = 1;

        while (true) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1) Send Messages");
            System.out.println("2) Show recently sent messages");
            System.out.println("3) Quit");
            System.out.print("Choose an option: ");
            String choice = input.nextLine().trim();

            switch (choice) {
                case "1":
                    if (!isLoggedIn) { System.out.println("You must login first."); break; }
                    if (messageCounter > messageLimit) { System.out.println("You have reached your message limit."); break; }

                    System.out.print("Enter recipient number (+27XXXXXXXXX): ");
                    String recipient = input.nextLine().trim();
                    Message tempMsg = new Message(messageCounter, recipient, "temp");
                    System.out.println(tempMsg.checkRecipientCell());
                    if (!tempMsg.checkRecipientCell().startsWith("Cell phone number successfully")) break;

                    System.out.print("Enter message (max 250 chars): ");
                    String content = input.nextLine().trim();
                    System.out.println(Message.checkMessageLength(content));
                    if (Message.checkMessageLength(content).contains("exceeds")) break;

                    Message msg = new Message(messageCounter, recipient, content);

                    System.out.println("\n--- MESSAGE OPTIONS ---");
                    System.out.println("1) Send message");
                    System.out.println("2) Disregard message");
                    System.out.println("3) Store message to send later");
                    System.out.print("Choose: ");
                    int action = Integer.parseInt(input.nextLine().trim());

                    System.out.println(msg.sendMessage(action));

                    if (action == 1) {
                        sentMessages.add(msg);
                        totalMessages++;
                        System.out.println("\nMESSAGE DETAILS:");
                        System.out.println(msg.printMessages());
                        System.out.println("Message ID Valid? " + msg.checkMessageID());
                        messageCounter++;
                    }
                    break;

                case "2":
                    System.out.println("--- RECENT MESSAGES ---");
                    if (sentMessages.isEmpty()) {
                        System.out.println("No messages sent yet.");
                    } else {
                        for (Message m : sentMessages) {
                            System.out.println(m.printMessages() + "\n");
                        }
                    }
                    break;

                case "3":
                    System.out.println("\nTotal messages sent: " + Message.returnTotalMessages(totalMessages));
                    System.out.println("Exiting QuickChat. Goodbye!");
                    input.close();
                    return;

                default:
                    System.out.println("Invalid selection.");
            }
        }
    }
}   

