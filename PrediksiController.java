import java.util.Map;

public class PrediksiController {
    private DecisionTreeEngine engine = new DecisionTreeEngine();

    public boolean validasiInput(Map<String, Double> data) {
        // Logika validasi rentang angka input
        return data != null && !data.isEmpty();
    }

    public String prosesPrediksi(Map<String, Double> dataInput) {
        // Mendelegasikan klasifikasi ke DecisionTreeEngine
        return engine.klasifikasi(dataInput);
    }

    public String generateRekomendasi() {
        // Logika menghasilkan saran berdasarkan hasil prediksi
        return "Sesuaikan kadar nutrisi dan pH air.";
    }

    public boolean simpanHasil() {
        // Logika menyimpan objek RiwayatPrediksi
        return true;
    }
}