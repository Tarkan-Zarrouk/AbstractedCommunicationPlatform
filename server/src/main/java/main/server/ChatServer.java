package main.server;

import org.java_websocket.WebSocket;
import org.java_websocket.framing.CloseFrame;
import org.java_websocket.handshake.ClientHandshake;
import org.java_websocket.server.WebSocketServer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.InetSocketAddress;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

/**
 * Process incoming, outgoing, and backend server requests for the chat server
 */
public class ChatServer extends WebSocketServer {
    /**
     * abstract logging library for backend
     */
    private static final Logger LOGGER = LoggerFactory.getLogger(ChatServer.class.getName());
    /**
     * Associates a socket to a username.
     */
    private final Map<WebSocket, String> clientConnection;

    /**
     * Total constructor for ChatServer object
     * @param inetSocketAddress Container of the internet protocol address and the port number (b/w 0 - 65535)
     */
    public ChatServer(InetSocketAddress inetSocketAddress) {
        super(inetSocketAddress);
        this.clientConnection = new HashMap<>();
    }

    /**
     * Client connection established causes onOpen to be called.
     * @param conn      The <code>WebSocket</code> instance this event is occurring on.
     * @param handshake The handshake of the websocket instance
     */
    @Override
    public void onOpen(WebSocket conn, ClientHandshake handshake) {
        String hostAddress = conn.getRemoteSocketAddress().getAddress().getHostAddress();
        int portNumber = conn.getRemoteSocketAddress().getPort();
        String socketStatus = conn.isOpen() ? "open" : "closed";
        LOGGER.info("Connection established at address {}, port {}, and is currently {}", hostAddress, portNumber, socketStatus);
    }

    /**
     * Client connection annihilated causes onClose to be called.
     * @param conn   The <code>WebSocket</code> instance this event is occurring on.
     * @param code   The codes can be looked up here: {@link CloseFrame}
     * @param reason Additional information string
     * @param remote Returns whether the closing of the connection was initiated by the remote host.
     */
    @Override
    public void onClose(WebSocket conn, int code, String reason, boolean remote) {
        if(this.clientConnection.get(conn) != null) {
            this.broadcast("User " + this.clientConnection.get(conn) + " has left the chatroom!");
        }
        this.clientConnection.remove(conn);
    }

    /**
     * Client message sent can be handled via here
     * @param conn    The <code>WebSocket</code> instance this event is occurring on.
     * @param message The UTF-8 decoded message that was received.
     */
    @Override
    public void onMessage(WebSocket conn, String message) {
        if(!this.clientConnection.containsKey(conn)) {
            if(this.clientConnection.containsValue(message)) {
                // call 'POLICY_VALIDATION' yet it's described as a status code of policy violation that's applied when terminating the program.
                conn.closeConnection(CloseFrame.POLICY_VALIDATION, "Username already exists");
                return;
            } else {
                this.clientConnection.put(conn, message);
                conn.send("Connection successfully established, welcome " + message + "!");
            }
        } else {
            LOGGER.debug("Register client sent: {}", message);
            String username = this.clientConnection.get(conn);
            String formattedMessage = "[" + username + "]: " + message;
            this.broadcast(formattedMessage);

        }
        LOGGER.debug("Server received {}", message);
    }

    /**
     * Called when errors occur. If an error does not belong to one specific websocket, the websocket will be null.
     * @param conn Can be null if their error does not belong to one specific websocket. For example if the servers port could not be bound.
     * @param ex   The exception causing this error
     */
    @Override
    public void onError(WebSocket conn, Exception ex) {
        LOGGER.error("Server-side error has occurred, see stack trace.", ex);
    }

    /**
     * Server successfully starts causes method activation.
     */
    @Override
    public void onStart() {
        LOGGER.info("Connection established at {} on port {}", LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss")), this.getPort());
    }
}
