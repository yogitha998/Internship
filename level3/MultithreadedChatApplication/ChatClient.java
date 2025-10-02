package level3.MultithreadedChatApplication;   
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class ChatClient {
    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("localhost", 1234);
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        out.println(name); // send name to server

        System.out.println("Connected to chat server.");
        new Thread(new Receiver(socket)).start();

        while (true) {
            String msg = sc.nextLine();
            out.println(msg);
        }
    }
}

class Receiver implements Runnable {
    private Socket socket;

    public Receiver(Socket socket) {
        this.socket = socket;
    }

    public void run() {
        try {
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            String message;
            while ((message = in.readLine()) != null) {
                System.out.println(">> " + message);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
