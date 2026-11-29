import java.util.ArrayList;
import java.util.List;

public class Petani extends User {
    private String lokasi_kebun;

    public Petani(int id_user, String nama, String username, String password, String lokasi_kebun) {
        super(id_user, nama, username, password);
        this.lokasi_kebun = lokasi_kebun;
    }

    public void inputKondisi() {
        // input kondisi nutrisi dan lingkungan
    }

    public List<RiwayatPrediksi> lihatRiwayat() {
        // Mengembalikan daftar riwayat prediksi
        return new ArrayList<>();
    }
}