import java.util.HashMap;
import java.util.Map;

public class Tanaman {
    private int id_tanaman;
    private String nama_tanaman;
    private double ph_min;
    private double ph_max;
    private double ppm_max;
    private double ppm_min;

    public Tanaman(int id_tanaman, String nama_tanaman, double ph_min, double ph_max, double ppm_min, double ppm_max) {
        this.id_tanaman = id_tanaman;
        this.nama_tanaman = nama_tanaman;
        this.ph_min = ph_min;
        this.ph_max = ph_max;
        this.ppm_min = ppm_min;
        this.ppm_max = ppm_max;
    }

    public Map<String, Double> getParameterIdeal() {
        Map<String, Double> parameter = new HashMap<>();
        parameter.put("ph_min", ph_min);
        parameter.put("ph_max", ph_max);
        parameter.put("ppm_min", ppm_min);
        parameter.put("ppm_max", ppm_max);
        return parameter;
    }
}