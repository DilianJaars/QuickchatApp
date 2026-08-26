import org.java_websocket.WebSocket;
import org.java_websocket.handshake.ClientHandshake;
import org.java_websocket.server.WebSocketServer;

import java.net.InetSocketAddress;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * WebSocket chat server. Deploys cleanly on Render as a Web Service because
 * Render's public routing understands HTTP/WebSocket upgrades, unlike raw TCP sockets.
 *
 * Simple text protocol:
 *  - The first message a client sends after connecting is treated as its username.
 *  - Every message after that is broadcast to everyone as "MSG:[username]: text".
 *  - "USERLIST:name1,name2,..." is broadcast whenever the online user set changes.
 */
public class ChatServer extends WebSocketServer {

    private final Map<WebSocket, String> connections = new ConcurrentHashMap<>();

    public ChatServer(int port) {
        super(new InetSocketAddress("0.0.0.0", port));
    }

    public static void main(String[] args) {
        int port = 10000; // Render's default expected port for web services
        String envPort = System.getenv("PORT");
        if (envPort != null && !envPort.isEmpty()) {
            try {
                port = Integer.parseInt(envPort);
            } catch (NumberFormatException ignored) {
            }
        }
        ChatServer server = new ChatServer(port);
        server.setReuseAddr(true);
        server.start();
        System.out.println("Chat WebSocket server listening on 0.0.0.0:" + port);
    }

    @Override
    public void onOpen(WebSocket conn, ClientHandshake handshake) {
        System.out.println("New connection from " + conn.getRemoteSocketAddress());
        // Username arrives as the first onMessage; nothing to do yet.
    }

    @Override
    public void onMessage(WebSocket conn, String message) {
        String existingUser = connections.get(conn);

        if (existingUser == null) {
            // First message = username registration
            String username = message == null || message.trim().isEmpty()
                    ? "Anonymous" + conn.hashCode()
                    : message.trim();
            connections.put(conn, username);
            System.out.println(username + " joined.");
            broadcast("MSG:" + username + " has joined the chat.");
            conn.send("MSG:Welcome, " + username + "!");
            broadcastUserList();
            return;
        }

        if (message.equalsIgnoreCase("/quit")) {
            conn.close();
            return;
        }

        String formatted = "MSG:[" + existingUser + "]: " + message;
        System.out.println(formatted);
        broadcast(formatted);
    }

    @Override
    public void onClose(WebSocket conn, int code, String reason, boolean remote) {
        String username = connections.remove(conn);
        if (username != null) {
            System.out.println(username + " disconnected.");
            broadcast("MSG:" + username + " has left the chat.");
            broadcastUserList();
        }
    }

    @Override
    public void onError(WebSocket conn, Exception ex) {
        System.out.println("Error: " + ex.getMessage());
    }

    @Override
    public void onStart() {
        System.out.println("Server started successfully.");
    }

    private void broadcastUserList() {
        StringBuilder sb = new StringBuilder("USERLIST:");
        for (String name : connections.values()) {
            sb.append(name).append(",");
        }
        broadcast(sb.toString());
    }
}
