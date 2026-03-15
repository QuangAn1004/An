import java.time.LocalDateTime;

public class KhuyenMai {
    private String maKM;
    private String tenKM;
    private String moTaKM;
    private LocalDateTime ngayBatDau;
    private LocalDateTime ngayKetThuc;
    private boolean trangThai;
    private double giaTriKM;
    private double diemYeuCau;
    private int soLuongToiThieu;

    public KhuyenMai() {}

    public KhuyenMai(String maKM, String tenKM, double giaTriKM) {
        this.maKM = maKM;
        this.tenKM = tenKM;
        this.giaTriKM = giaTriKM;
    }

    public String getMaKM() { return maKM; }
    public void setMaKM(String maKM) { this.maKM = maKM; }

    public String getTenKM() { return tenKM; }
    public void setTenKM(String tenKM) { this.tenKM = tenKM; }

    public String getMoTaKM() { return moTaKM; }
    public void setMoTaKM(String moTaKM) { this.moTaKM = moTaKM; }

    public LocalDateTime getNgayBatDau() { return ngayBatDau; }
    public void setNgayBatDau(LocalDateTime ngayBatDau) { this.ngayBatDau = ngayBatDau; }

    public LocalDateTime getNgayKetThuc() { return ngayKetThuc; }
    public void setNgayKetThuc(LocalDateTime ngayKetThuc) { this.ngayKetThuc = ngayKetThuc; }

    public boolean isTrangThai() { return trangThai; }
    public void setTrangThai(boolean trangThai) { this.trangThai = trangThai; }

    public double getGiaTriKM() { return giaTriKM; }
    public void setGiaTriKM(double giaTriKM) { this.giaTriKM = giaTriKM; }

    public double getDiemYeuCau() { return diemYeuCau; }
    public void setDiemYeuCau(double diemYeuCau) { this.diemYeuCau = diemYeuCau; }

    public int getSoLuongToiThieu() { return soLuongToiThieu; }
    public void setSoLuongToiThieu(int soLuongToiThieu) { this.soLuongToiThieu = soLuongToiThieu; }
}