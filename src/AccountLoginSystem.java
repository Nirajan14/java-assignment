// Custom Exception
class AccountException extends Exception {
    public AccountException(String msg) {
        super(msg);
    }
}

// Abstract Class
abstract class Account {
    private String username;
    private String password;

    public Account(String username, String password) throws AccountException {
        if (username == null || username.trim().isEmpty())
            throw new AccountException("Username cannot be empty!");
        if (password == null || password.trim().isEmpty())
            throw new AccountException("Password cannot be empty!");
        this.username = username;
        this.password = password;
    }

    public String getUsername() { return username; }
    protected String getPassword() { return password; }

    public abstract void login(String username, String password) throws AccountException;
}

// GoogleAccount Class
class GoogleAccount extends Account {
    public GoogleAccount(String username, String password) throws AccountException {
        super(username, password);
    }

    @Override
    public void login(String username, String password) throws AccountException {
        if (!getUsername().equals(username) || !getPassword().equals(password))
            throw new AccountException("Google login failed!");
        System.out.println("Google account " + username + " logged in successfully.");
    }
}

// FacebookAccount Class
class FacebookAccount extends Account {
    public FacebookAccount(String username, String password) throws AccountException {
        super(username, password);
    }

    @Override
    public void login(String username, String password) throws AccountException {
        if (!getUsername().equals(username) || !getPassword().equals(password))
            throw new AccountException("Facebook login failed!");
        System.out.println("Facebook account " + username + " logged in successfully.");
    }
}

// TwitterAccount Class
class TwitterAccount extends Account {
    public TwitterAccount(String username, String password) throws AccountException {
        super(username, password);
    }

    @Override
    public void login(String username, String password) throws AccountException {
        if (!getUsername().equals(username) || !getPassword().equals(password))
            throw new AccountException("Twitter login failed!");
        System.out.println("Twitter account " + username + " logged in successfully.");
    }
}

// Main
public class AccountLoginSystem {
    public static void main(String[] args) {
        try {
            Account google = new GoogleAccount("alice@gmail.com", "pass123");
            Account facebook = new FacebookAccount("bob@fb.com", "fbpass");
            Account twitter = new TwitterAccount("charlie@twitter.com", "twpass");

            Account[] accounts = { google, facebook, twitter };

            // Polymorphism
            accounts[0].login("alice@gmail.com", "pass123"); // correct
            accounts[1].login("bob@fb.com", "wrong");       // wrong, triggers exception
            accounts[2].login("charlie@twitter.com", "twpass"); // correct

        } catch (AccountException e) {
            System.out.println("Login Error: " + e.getMessage());
        }
    }
}
