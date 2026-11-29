package main;


import main.server.ChatServer;

public class Main {
    static void main() {
        ChatServer chatServer = new ChatServer(5000);
        chatServer.start();
    }
}
