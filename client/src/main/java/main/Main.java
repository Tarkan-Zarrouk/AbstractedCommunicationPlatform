package main;

import main.client.ChatClient;
import org.java_websocket.drafts.Draft_6455;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.Scanner;

public class Main {
    static void main() throws URISyntaxException {
        System.out.print("Enter the name you wish to register: ");
        // note that object allocation for new Draft_6455 is RFC protocol 6455 (i.e., bidirectional connection) for websocket communication
        // note that the port can exist within the range of 0 and 65535 inclusive :D (8080 is what I used back in hs during web dev)
        ChatClient clientConnection = new ChatClient(new URI("ws://localhost:8080"), new Draft_6455(), new Scanner(System.in).next());
        clientConnection.connect();
        Scanner userInput = new Scanner(System.in);
        while(userInput.hasNextLine()) {
            String userMessage = userInput.nextLine();
            clientConnection.send(userMessage);
        }
    }
}
