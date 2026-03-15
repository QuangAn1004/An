public class LoaiBan {
    private String maLB;
    private String tenLB;
    private int soGhe;

    // Constructor (Tương đương +loaiBan() trong sơ đồ)
    public LoaiBan() {
    }

    public LoaiBan(String maLB, String tenLB, int soGhe) {
        this.maLB = maLB;
        this.tenLB = tenLB;
        this.soGhe = soGhe;
    }

    // Getters and Setters
    public String getMaLB() { return maLB; }
    public void setMaLB(String maLB) { this.maLB = maLB; }

    public String getTenLB() { return tenLB; }
    public void setTenLB(String tenLB) { this.tenLB = tenLB; }

    public int getSoGhe() { return soGhe; }
    public void setSoGhe(int soGhe) { this.soGhe = soGhe; }
}