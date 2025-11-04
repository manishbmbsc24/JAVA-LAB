import java.io.*;
import java.net.*;

public class Lab10_ChatClient {
    public static void main(String[] args) throws Exception {
        Socket s = new Socket("localhost", 5000);
        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);
        BufferedReader stdin = new BufferedReader(new InputStreamReader(System.in));

        String msg;
        while (true) {
            System.out.print("You: ");
            out.println(stdin.readLine());
            msg = in.readLine();
            System.out.println("Server: " + msg);
            if (msg.equalsIgnoreCase("bye")) break;
        }
        s.close();
    }
}
