package gui;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.net.Socket;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class ChatClientGUI extends JFrame {

    private JTextArea chatArea;
    private JTextField messageField;
    private JButton sendButton;

    private BufferedReader reader;
    private PrintWriter writer;
    private Socket socket;

    public ChatClientGUI() {

        String username = JOptionPane.showInputDialog(this, "Enter Username");

        try {

                socket = new Socket("localhost", 5000);

                reader = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

                writer = new PrintWriter(
                    socket.getOutputStream(), true);

            // Send username first
            writer.println(username);

        } catch (IOException e) {

            JOptionPane.showMessageDialog(this,
                    "Cannot connect to server!");

            System.exit(0);

        }

        setTitle("Java Chat - " + username);
        setSize(600, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                closeResources();
                System.exit(0);
            }
        });

        chatArea = new JTextArea();
        chatArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(chatArea);

        messageField = new JTextField();

        sendButton = new JButton("Send");

        JPanel bottom = new JPanel(new BorderLayout());

        bottom.add(messageField, BorderLayout.CENTER);
        bottom.add(sendButton, BorderLayout.EAST);

        add(scrollPane, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        // Send button
        sendButton.addActionListener(e -> sendMessage());

        // Press Enter to send
        messageField.addActionListener(e -> sendMessage());

        // Receive messages
        new Thread(() -> {

            try {

                String msg;

                while ((msg = reader.readLine()) != null) {

                    chatArea.append(msg + "\n");

                }

            } catch (IOException ignored) {
            }

        }).start();

        setVisible(true);
    }

    private void closeResources() {
        try {
            if (writer != null) writer.close();
        } catch (Exception ignored) {}
        try {
            if (reader != null) reader.close();
        } catch (Exception ignored) {}
        try {
            if (socket != null && !socket.isClosed()) socket.close();
        } catch (Exception ignored) {}
    }

    private void sendMessage() {

        String message = messageField.getText().trim();

        if (!message.isEmpty()) {

            writer.println(message);

            messageField.setText("");

        }

    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(ChatClientGUI::new);

    }
}