package main.server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.logging.Logger;

public class ChatServer {
    private static final Logger LOGGER = Logger.getLogger(ChatServer.class.getName());
    ExecutorService threadPool = java.util.concurrent.Executors.newFixedThreadPool(10);
    private final int port;
    public ChatServer(int port) {
        this.port = port;
    }

    public void start() {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Listening on port: " + this.port);
            while(!serverSocket.isClosed()) {
                Socket userSocket = serverSocket.accept();
                LOGGER.info("New user connected: " + userSocket.getInetAddress().getHostAddress());
            }
        } catch (IOException e) {
            LOGGER.severe("Error starting server: " + e.getMessage());
        } finally {
            threadPool.close();
        }
    }
}
