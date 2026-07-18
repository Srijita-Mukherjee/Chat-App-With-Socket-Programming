package server;
import common.ChatLogger;
import java.io.*;
import java.net.Socket;

public class ClientHandler extends Thread {

    private Socket socket;
    private BufferedReader reader;
    private PrintWriter writer;
    private String username;

    public ClientHandler(Socket socket) {
        this.socket = socket;

        try {
            reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            writer = new PrintWriter(socket.getOutputStream(), true);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void run() {

        try {

            // First message from client is username
            username = reader.readLine();

            broadcast("🔵 " + username + " joined the chat.");

            String message;

            while ((message = reader.readLine()) != null) {

                broadcast(username + " : " + message);

            }

        } catch (IOException e) {

            System.out.println(username + " disconnected.");

        } finally {

            ChatServer.clients.remove(this);

            broadcast("🔴 " + username + " left the chat.");

            try {
                socket.close();
            } catch (IOException ignored) {
            }

        }

    }

    private void broadcast(String message) {
     
        System.out.println(message);
        ChatLogger.log(message);
        for (ClientHandler client : ChatServer.clients) {

            client.writer.println(message);

        }

    }

}