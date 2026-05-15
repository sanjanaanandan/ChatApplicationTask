package task;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class ChatClient {

    private static final String SERVER_ADDRESS = "localhost";
    private static final int SERVER_PORT = 1234;

    public static void main(String[] args) {

        try {

            Socket socket = new Socket(SERVER_ADDRESS, SERVER_PORT);

            System.out.println("Connected to Chat Server");

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            PrintWriter out = new PrintWriter(
                    socket.getOutputStream(), true);

            Scanner scanner = new Scanner(System.in);

            // Thread for receiving messages
            Thread receiveThread = new Thread(() -> {

                String serverMessage;

                try {

                    while ((serverMessage = in.readLine()) != null) {

                        System.out.println(serverMessage);
                    }

                } catch (IOException e) {
                    e.printStackTrace();
                }
            });

            receiveThread.start();

            // Sending messages
            while (true) {

                String message = scanner.nextLine();

                out.println(message);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}