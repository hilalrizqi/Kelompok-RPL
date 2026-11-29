public class User {
    private int id_user;
    private String nama;
    private String username;
    private String password;

    public User(int id_user, String nama, String username, String password) {
        this.id_user = id_user;
        this.nama = nama;
        this.username = username;
        this.password = password;
    }

    public boolean login() {
        // Logika autentikasi user
        return true;
    }

    public void logout() {
        // Logika keluar sesi
    }
}