public public class RiwayatPrediksi {
    private int id_prediksi;
    private int id_user;
    private int id_tanaman;
    private double nilai_ph;
    private double nilai_ppm;
    private double nilai_suhu;
    private double nilai_kelembapan;
    private String hasil_prediksi;
    private String saran;

    public RiwayatPrediksi(int id_prediksi, int id_user, int id_tanaman, double nilai_ph,
                           double nilai_ppm, double nilai_suhu, double nilai_kelembapan,
                           String hasil_prediksi, String saran) {
        this.id_prediksi = id_prediksi;
        this.id_user = id_user;
        this.id_tanaman = id_tanaman;
        this.nilai_ph = nilai_ph;
        this.nilai_ppm = nilai_ppm;
        this.nilai_suhu = nilai_suhu;
        this.nilai_kelembapan = nilai_kelembapan;
        this.hasil_prediksi = hasil_prediksi;
        this.saran = saran;
    }

    public boolean simpan() {
        // Logika menyimpan catatan riwayat ke database
        return true;
    }
} {
    
}
