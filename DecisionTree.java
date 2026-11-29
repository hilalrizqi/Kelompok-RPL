import java.util.List;
import java.util.Map;

public class DecisionTreeEngine {
    private String model_file;
    private Object tree_nodes;
    private float akurasi;
    private double txt_kelembapan;

    public void latihanModel(List<String[]> dataset) {
        // Logika pelatihan algoritma Decision Tree
    }

    public String klasifikasi(Map<String, Double> fitur) {
        // Logika prediksi kelas berdasarkan pohon keputusan
        return "Optimal";
    }

    public float evaluasiModel() {
        // Mengembalikan nilai akurasi model
        return this.akurasi;
    }
}