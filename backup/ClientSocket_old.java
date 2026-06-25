import java.io.*;
import java.net.*;
import java.util.Scanner;

public class ClientSocket {

    public static void main(String[] args) {

        try {

            Socket socket = new Socket("localhost", 5000);

            System.out.println("Connected To Server");

            Scanner sc = new Scanner(System.in);

            BufferedWriter bw = new BufferedWriter(
                    new OutputStreamWriter(socket.getOutputStream()));

            BufferedReader br = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            System.out.print("Enter Message : ");
            String msg = sc.nextLine();

            bw.write(msg);
            bw.newLine();
            bw.flush();

            String reply = br.readLine();

            System.out.println("Reply From Server : " + reply);

            br.close();
            bw.close();
            socket.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}