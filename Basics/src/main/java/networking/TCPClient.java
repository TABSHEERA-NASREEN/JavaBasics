package networking;

import java.io.*;
import java.net.*;

public class TCPClient {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("localhost", 5000); // Connect to server
            System.out.println("Connected to server");

            BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter output = new PrintWriter(socket.getOutputStream(), true);

            output.println("Hello Server!"); // Send message

            String response = input.readLine();
            System.out.println("Server says: " + response);

            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
