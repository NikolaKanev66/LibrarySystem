import java.io.*;
import java.net.Socket;


public class ClientHandler implements Runnable{
    private Socket socket;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {

        try {

            BufferedReader input = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            PrintWriter output = new PrintWriter(
                    socket.getOutputStream(), true);

            boolean running = true;

            while (running) {

                output.println("1. Login");
                output.println("2. Register");
                output.println("3. Exit");
                output.println("Choose:");

                String choice = input.readLine();

                if (choice == null) {
                    break;
                }

                if (choice.equals("1")) {

                    output.println("Username:");
                    String username = input.readLine();

                    output.println("Password:");
                    String password = input.readLine();

                    User user = LibraryData.login(username, password);

                    if (user == null) {
                        output.println("Invalid username or password!");
                    } else {

                        output.println("Login successful!");
                        output.println("ROLE:" + user.getRole());

                        boolean loggedIn = true;

                        while (loggedIn) {

                            if (user instanceof Librarian) {

                                output.println("1. Add book");
                                output.println("2. Remove book");
                                output.println("3. Logout");

                                choice = input.readLine();

                                if (choice.equals("1")) {

                                    output.println("Book title:");
                                    String title = input.readLine();

                                    output.println("Book author:");
                                    String author = input.readLine();

                                    output.println("Publication year:");
                                    int year = Integer.parseInt(input.readLine());

                                    LibraryData.addBook(
                                            new Book(title, author, year));

                                    output.println("Book added successfully!");
                                }

                                else if (choice.equals("2")) {

                                    output.println("Book title:");
                                    String title = input.readLine();

                                    if (LibraryData.removeBook(title)) {
                                        output.println("Book removed!");
                                    } else {
                                        output.println("Book not found!");
                                    }
                                }

                                else if (choice.equals("3")) {
                                    loggedIn = false;
                                }
                            }

                            else if (user instanceof Reader) {

                                output.println("1. Show available books");
                                output.println("2. Borrow book");
                                output.println("3. Logout");

                                choice = input.readLine();

                                if (choice.equals("1")) {

                                    output.println(LibraryData.getAvailableBooks());
                                    output.println("END");
                                }

                                else if (choice.equals("2")) {

                                    output.println("Book title:");
                                    String title = input.readLine();

                                    if (LibraryData.borrowBook(title)) {
                                        output.println("Book borrowed successfully!");
                                    } else {
                                        output.println("Book is not available!");
                                    }
                                }

                                else if (choice.equals("3")) {
                                    loggedIn = false;
                                }
                            }

                            else if (user instanceof Author) {

                                output.println("1. Add my book");
                                output.println("2. Logout");

                                choice = input.readLine();

                                if (choice.equals("1")) {

                                    output.println("Book title:");
                                    String title = input.readLine();

                                    output.println("Publication year:");
                                    int year = Integer.parseInt(input.readLine());

                                    LibraryData.addBook(
                                            new Book(title, user.getUsername(), year));

                                    output.println("Book added successfully!");
                                }

                                else if (choice.equals("2")) {
                                    loggedIn = false;
                                }
                            }
                        }
                    }
                }

                else if (choice.equals("2")) {

                    output.println("User type (Librarian/Reader/Author):");
                    String role = input.readLine();

                    output.println("Username:");
                    String username = input.readLine();

                    output.println("Password:");
                    String password = input.readLine();

                    try {

                        User user = UserFactory.createUser(
                                role, username, password);

                        if (LibraryData.register(user)) {
                            output.println("Registration successful!");
                        } else {
                            output.println("Username already exists!");
                        }

                    } catch (CredentialsException e) {
                        output.println(e.getMessage());
                    }
                }

                else if (choice.equals("3")) {
                    running = false;
                }
            }

            socket.close();

        } catch (IOException e) {
            System.out.println("Client disconnected!");
        }
    }
}
