package main.client;

import org.java_websocket.client.WebSocketClient;
import org.java_websocket.drafts.Draft;
import org.java_websocket.handshake.ServerHandshake;

import java.net.URI;

/**
 * User connection handler
 */
public class ChatClient extends WebSocketClient {
    private final String username;
    /**
     * Total constructor of user connection
     * @param serverUri Address handler of the client's connection
     * @param draft Websocket protocol (new Draft_6455() allocates RFC protocol 6455 (i.e., bidirectional connection))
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

    }

    @Override
    public void onError(Exception ex) {

    }
}
