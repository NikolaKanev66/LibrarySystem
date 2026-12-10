public class UserFactory {
    public static User createUser(String role, String username, String password)
            throws CredentialsException {

        if (role.equalsIgnoreCase("Librarian")) {

            if (!username.startsWith("lib_") ||
                    username.length() < 5 ||
                    password.length() < 8) {

                throw new CredentialsException("Invalid librarian credentials!");
            }

            return new Librarian(username, password);
        }

        else if (role.equalsIgnoreCase("Reader")) {

            if (!username.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$") ||
                    password.length() < 6) {

                throw new CredentialsException("Invalid reader credentials!");
            }

            return new Reader(username, password);
        }

        else if (role.equalsIgnoreCase("Author")) {

            if (!username.matches("[a-zA-Z]+") ||
                    username.length() < 3 ||
                    password.length() < 8) {

                throw new CredentialsException("Invalid author credentials!");
            }

            return new Author(username, password);
        }

        throw new CredentialsException("Unknown user type!");
    }
}
