import java.util.ArrayList;
import java.io.*;

public class LibraryData {
    private static ArrayList<User> users = new ArrayList<>();
    private static ArrayList<Book> books = new ArrayList<>();

    public static synchronized void loadData() {

        try {
            ObjectInputStream userInput =
                    new ObjectInputStream(new FileInputStream("users.bin"));

            users = (ArrayList<User>) userInput.readObject();

            userInput.close();

        } catch (Exception e) {
            users = new ArrayList<>();
        }

        try {
            ObjectInputStream bookInput =
                    new ObjectInputStream(new FileInputStream("books.bin"));

            books = (ArrayList<Book>) bookInput.readObject();

            bookInput.close();

        } catch (Exception e) {
            books = new ArrayList<>();
        }
    }

    public static synchronized void saveUsers() {

        try {
            ObjectOutputStream output =
                    new ObjectOutputStream(new FileOutputStream("users.bin"));

            output.writeObject(users);
            output.close();

        } catch (IOException e) {
            System.out.println("Error saving users!");
        }
    }

    public static synchronized void saveBooks() {

        try {
            ObjectOutputStream output =
                    new ObjectOutputStream(new FileOutputStream("books.bin"));

            output.writeObject(books);
            output.close();

        } catch (IOException e) {
            System.out.println("Error saving books!");
        }
    }

    public static synchronized boolean register(User user) {

        for (int i = 0; i < users.size(); i++) {

            if (users.get(i).getUsername().equals(user.getUsername())) {
                return false;
            }
        }

        users.add(user);
        saveUsers();

        return true;
    }

    public static synchronized User login(String username, String password) {

        for (int i = 0; i < users.size(); i++) {

            User user = users.get(i);

            if (user.getUsername().equals(username) &&
                    user.getPassword().equals(password)) {

                return user;
            }
        }

        return null;
    }

    public static synchronized void addBook(Book book) {

        books.add(book);
        saveBooks();
    }

    public static synchronized boolean removeBook(String title) {

        for (int i = 0; i < books.size(); i++) {

            if (books.get(i).getTitle().equalsIgnoreCase(title)) {

                books.remove(i);
                saveBooks();

                return true;
            }
        }

        return false;
    }

    public static synchronized String getAvailableBooks() {

        String result = "";

        for (int i = 0; i < books.size(); i++) {

            if (books.get(i).isAvailable()) {
                result += books.get(i).toString() + "\n";
            }
        }

        if (result.isEmpty()) {
            return "No available books!";
        }

        return result;
    }

    public static synchronized boolean borrowBook(String title) {

        for (int i = 0; i < books.size(); i++) {

            Book book = books.get(i);

            if (book.getTitle().equalsIgnoreCase(title) &&
                    book.isAvailable()) {

                book.setAvailable(false);
                saveBooks();

                return true;
            }
        }

        return false;
    }
}
