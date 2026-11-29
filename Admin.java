public class Admin extends User {
    private String hak_akses;

    public Admin(int id_user, String nama, String username, String password, String hak_akses) {
        super(id_user, nama, username, password);
        this.hak_akses = hak_akses;
    }

    public void uploadDatabase() {
        // Logika unggah dataset ke sistem
    }

    public void latihModel() {
        // Logika memicu pelatihan model Decision Tree
    }
}