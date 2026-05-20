/**
 * Kelas User merepresentasikan pengguna sistem toko.
 */
public class User {
    private int id;
    private String username;
    private String password;
    private boolean loggedIn;

    public User(int id, String username, String password) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.loggedIn = false;
    }

    /**
     * Melakukan proses login dengan memvalidasi username dan password.
     * @return true jika kredensial cocok, false jika tidak.
     */
    public boolean login(String username, String password) {
        if (this.username.equals(username) && this.password.equals(password)) {
            this.loggedIn = true;
            return true;
        }
        return false;
    }

    /**
     * Melakukan proses logout.
     */
    public void logout() {
        this.loggedIn = false;
        System.out.println("[INFO] User '" + this.username + "' berhasil logout.");
    }

    // --- Getters ---
    public int getId() { return id; }
    public String getUsername() { return username; }
    public boolean isLoggedIn() { return loggedIn; }
}
