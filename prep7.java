package exp10;
import java.net.*;
import java.io.*;

public class prep7 {
    public static void main(String[] args) {
        try {
            ServerSocket ss = new ServerSocket(1055);

            System.out.println("Server Started");

            while (true) {
                Socket s = ss.accept();

                System.out.println("Client Connected");

                BufferedReader in = new BufferedReader(
                    new InputStreamReader(s.getInputStream()));

                PrintWriter out = new PrintWriter(
                    s.getOutputStream(), true);

                String msg = in.readLine();

                System.out.println("Received: " + msg);

               //out.println("Welcome Client");

                //System.out.println("Reply: Welcome Client");

                s.close();

                System.out.println("Connection Closed");

            }
        }
        catch (BindException e) {
            System.out.println("Port is already in use");
        }
        catch (Exception e) {
            System.out.println("Server Error");
        }
    }
}