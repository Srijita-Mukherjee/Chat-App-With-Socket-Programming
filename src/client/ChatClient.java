package client;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class ChatClient {

    private static final String HOST = "localhost";
    private static final int PORT = 5000;

    public static void main(String[] args) {

        try (
                Socket socket = new Socket(HOST, PORT);
                Scanner scanner = new Scanner(System.in);
                BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter writer = new PrintWriter(socket.getOutputStream(), true)
        ) {

            System.out.print("Enter Username: ");
            String username = scanner.nextLine();

            writer.println(username);

            System.out.println("Connected to Server!");

            Thread receiveThread = new Thread(() -> {

                try {

                    String message;

                    while ((message = reader.readLine()) != null) {

                        System.out.println(message);

                    }

                } catch (IOException e) {

                    System.out.println("Disconnected.");

                }

            });

            receiveThread.start();

            while (true) {

                String message = scanner.nextLine();

                writer.println(message);

            }

        } catch (IOException e) {

            e.printStackTrace();

        }

    }

}