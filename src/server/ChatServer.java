package server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class ChatServer {

    public static final int PORT = 5000;

    // Stores all connected clients
    public static List<ClientHandler> clients = new ArrayList<>();

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println(" Java Chat Server Started");
        System.out.println("=================================");

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {

            System.out.println("Server is listening on port " + PORT);

            while (true) {

                Socket socket = serverSocket.accept();

                System.out.println("New client connected: "
                        + socket.getInetAddress().getHostAddress());

                ClientHandler clientHandler = new ClientHandler(socket);

                clients.add(clientHandler);

                clientHandler.start();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}