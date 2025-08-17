// Custom Exception
class LoginException extends Exception {
    public LoginException(String msg) {
        super(msg);
    }
}

// Abstract Class
abstract class User {
    private String username;
    private String password;

    public User(String username, String password) throws LoginException {
        if (username == null || username.trim().isEmpty())
            throw new LoginException("Username cannot be empty!");
        if (password == null || password.trim().isEmpty())
            throw new LoginException("Password cannot be empty!");
        this.username = username;
        this.password = password;
    }

    public String getUsername() { return username; }
    protected String getPassword() { return password; }

    public abstract void login(String username, String password) throws LoginException;
}

// Admin Class
class Admin extends User {
    public Admin(String username, String password) throws LoginException {
        super(username, password);
    }

    @Override
    public void login(String username, String password) throws LoginException {
        if (!getUsername().equals(username) || !getPassword().equals(password))
            throw new LoginException("Admin login failed!");
        System.out.println("Admin " + username + " logged in successfully.");
    }
}

// Editor Class
class Editor extends User {
    public Editor(String username, String password) throws LoginException {
        super(username, password);
    }

    @Override
    public void login(String username, String password) throws LoginException {
        if (!getUsername().equals(username) || !getPassword().equals(password))
            throw new LoginException("Editor login failed!");
        System.out.println("Editor " + username + " logged in successfully.");
    }
}

// Viewer Class
class Viewer extends User {
    public Viewer(String username, String password) throws LoginException {
        super(username, password);
    }

    @Override
    public void login(String username, String password) throws LoginException {
        if (!getUsername().equals(username) || !getPassword().equals(password))
            throw new LoginException("Viewer login failed!");
        System.out.println("Viewer " + username + " logged in successfully.");
    }
}

// Main
public class UserLoginSystem {
    public static void main(String[] args) {
        try {
            User admin = new Admin("admin1", "pass123");
            User editor = new Editor("editor1", "edit456");
            User viewer = new Viewer("viewer1", "view789");

            // Polymorphism
            User[] users = { admin, editor, viewer };

            users[0].login("admin1", "pass123");   // correct
            users[1].login("editor1", "edit456");  // correct
            users[2].login("viewer1", "wrong");    // wrong, triggers exception

        } catch (LoginException e) {
            System.out.println("Login Error: " + e.getMessage());
        }
    }
}
