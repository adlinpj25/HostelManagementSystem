import java.io.*;
import java.net.*;

public class Server {

    public static void main(String[] args) {

        try {

            ServerSocket server = new ServerSocket(5000);

            System.out.println("Server Started...");
            System.out.println("Waiting For Client...");

            Socket socket = server.accept();

            System.out.println("Client Connected");

            BufferedReader br = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            BufferedWriter bw = new BufferedWriter(
                    new OutputStreamWriter(socket.getOutputStream()));

            String message = br.readLine();

            System.out.println("Message From Client : " + message);

            bw.write("Welcome Client");
            bw.newLine();
            bw.flush();

            System.out.println("Reply Sent");

            br.close();
            bw.close();
            socket.close();
            server.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}