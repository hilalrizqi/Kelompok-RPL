public class FormPrediksiView {
    private double txt_ph;
    private double txt_ppm;
    private double txt_suhu;
    private double txt_kelembapan;

    public void renderForm() {
        // Logika menampilkan antarmuka form input
    }

    public void displayHasil(String status, String saran) {
        System.out.println("Status Prediksi : " + status);
        System.out.println("Saran Perawatan : " + saran);
    }
}