import java.io.*;
import java.net.Socket;
import java.util.Scanner;


public class LibraryClient {
    public static void main(String[] args) {

        try {

            Socket socket = new Socket("localhost", 5000);

            BufferedReader input = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            PrintWriter output = new PrintWriter(
                    socket.getOutputStream(), true);

            Scanner scanner = new Scanner(System.in);

            String message;

            while ((message = input.readLine()) != null) {

                if (message.equals("END")) {
                    continue;
                }

                System.out.println(message);

                if (message.equals("Choose:") ||
                        message.equals("Username:") ||
                        message.equals("Password:") ||
                        message.equals("User type (Librarian/Reader/Author):") ||
                        message.equals("Book title:") ||
                        message.equals("Book author:") ||
                        message.equals("Publication year:")) {

                    String answer = scanner.nextLine();

                    output.println(answer);
                }
            }

            socket.close();

        } catch (IOException e) {

            System.out.println("Cannot connect to server!");
        }
    }
}
