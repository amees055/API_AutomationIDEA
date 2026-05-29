package pojos;

public class LoginPOJO {
    private String username;
    private String password;
    private int expiresInMins;

    // Constructor
    public LoginPOJO(String username, String password, int expiresInMins) {
        this.username = username;
        this.password = password;
        this.expiresInMins = expiresInMins;
    }

    // Getters and Setters
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public int getExpiresInMins() { return expiresInMins; }
    public void setExpiresInMins(int expiresInMins) { this.expiresInMins = expiresInMins; }
}

