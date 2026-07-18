package common;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ChatLogger {

    private static final String FILE_NAME = "logs/chatlog.txt";

    public static synchronized void log(String message) {

        try {

            File folder = new File("logs");
            if (!folder.exists()) {
                folder.mkdir();
            }

            FileWriter writer = new FileWriter(FILE_NAME, true);

            String time = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));

            writer.write("[" + time + "] " + message + "\n");

            writer.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}