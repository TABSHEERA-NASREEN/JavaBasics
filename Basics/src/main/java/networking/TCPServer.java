package networking;

import java.io.*;
import java.net.*;

public class TCPServer {
    public static void main(String[] args) {
        try {
            ServerSocket server = new ServerSocket(5000); // Create a server on port 5000
            System.out.println("Server is waiting for client...");

            Socket socket = server.accept(); // Accept incoming client connection
            System.out.println("Client connected!");

            BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter output = new PrintWriter(socket.getOutputStream(), true);

            String message = input.readLine();
            System.out.println("Received: " + message);

            output.println("Hello from Server!"); // Send response

            socket.close();
            server.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

