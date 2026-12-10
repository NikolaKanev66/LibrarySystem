public class Author extends User{
    public Author(String username, String password) {
        super(username, password);
    }

    @Override
    public String getRole() {
        return "Author";
    }
}
