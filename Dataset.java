public import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Dataset {
    private int id_dataset;
    private String file_path;
    private int jumlah_baris;
    private LocalDate tgl_unggah;

    public Dataset(int id_dataset, String file_path, int jumlah_baris, LocalDate tgl_unggah) {
        this.id_dataset = id_dataset;
        this.file_path = file_path;
        this.jumlah_baris = jumlah_baris;
        this.tgl_unggah = tgl_unggah;
    }

    public List<String[]> readCSV() {
        // Logika membaca file CSV menjadi struktur baris & kolom
        return new ArrayList<>();
    }
} {
    
}
