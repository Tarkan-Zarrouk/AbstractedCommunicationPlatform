package main;


import main.server.ChatServer;
import org.java_websocket.server.WebSocketServer;

import java.net.InetSocketAddress;

public class Main {
    static void main() {
        WebSocketServer server = new ChatServer(new InetSocketAddress("localhost", 8080));
        server.start();
    }
}
