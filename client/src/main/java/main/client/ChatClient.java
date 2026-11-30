package main.client;

import org.java_websocket.client.WebSocketClient;
import org.java_websocket.drafts.Draft;
import org.java_websocket.handshake.ServerHandshake;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.URI;

/**
 * User connection handler
 */
public class ChatClient extends WebSocketClient {
    /**
     * abstract logging library for frontend debugging
     */
    private static final Logger LOGGER = LoggerFactory.getLogger(ChatClient.class.getName());
    /**
     * User's identification upon successful websocket connection
     */
    private final String username;
    /**
     * Total constructor of user connection
     * @param serverUri Address handler of the client's connection
     * @param draft Websocket protocol (new Draft_6455() allocates RFC protocol 6455 (i.e., bidirectional connection))
     * @param username User's identification upon successful websocket connection
     */
    public ChatClient(final URI serverUri, final Draft draft, final String username) {
        super(serverUri, draft);
        this.username = username;
    }

    /**
     * User connection established successfully
     * @param handshakedata The handshake of the websocket instance
     */
    @Override
    public void onOpen(ServerHandshake handshakedata) {
        LOGGER.info("Connection established with server at {}. Sending username: {}", this.getURI(), this.username);
        this.send(username);
    }

    /**
     * Receiving client-side messages successfully
     * @param message The UTF-8 decoded message that was received.
     */
    @Override
    public void onMessage(String message) {
        System.out.println(message);
    }

    @Override
    public void onClose(int code, String reason, boolean remote) {
        /*
         * There's a few codes corresponding to specific reasons:
         * 1) 1000 - normal closure, no errors whatsoever
         * 2) 1001 - server shutdown (zoiks scoob)
         * 3) 1002 - protocol error (something to do with the RFC websocket bidirectional communication failing => not good :( )
         * 4) 1008 - policy violation (i.e., you register under another username)
         * 5) 1011 - unintentional server error
         */
        switch (code) {
            case 1000:
                LOGGER.info("Successfully disconnected from server at {}. Code: {}, Reason: {}", this.getURI(), code, reason);
                break;
            case 1002:
                LOGGER.error("Protocol error occurred. Code: {}, Reason: {}", code, reason);
                break;
            case 1001:
                LOGGER.info("Server is shutting down. Code: {}, Reason: {}", code, reason);
                break;
            case 1008:
                LOGGER.warn("Connection rejected. Code: {}, Reason: {}", code, reason);
                break;
            default:
                LOGGER.info("Connection closed. Code: {}, Reason: {}", code, reason);
                break;
        }
    }

    @Override
    public void onError(Exception ex) {
        LOGGER.error("Client-side error has occurred, see stack trace.", ex);
    }
}
