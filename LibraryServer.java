import java.io.*;
import java.net.*;



public class LibraryServer {
    public static void main(String[] args) {

        LibraryData.loadData();

        try {

            ServerSocket serverSocket = new ServerSocket(5000);

            System.out.println("Library server started!");

            while (true) {

                Socket socket = serverSocket.accept();

                System.out.println("New client connected!");

                ClientHandler handler = new ClientHandler(socket);

                Thread thread = new Thread(handler);

                thread.start();
            }

        } catch (IOException e) {

            System.out.println("Server error!");
        }
    }
}
