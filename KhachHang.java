import java.time.LocalDate;

public class KhachHang {
    private String maKH;
    private LocalDate ngayThamGia;
    private String soDienThoai;
    private String ten;
    private int diemTichLuy;
    private boolean trangThai;
    private KhuyenMai khuyenMai;

    public KhachHang() {}

    public KhachHang(String maKH, String ten, int diemTichLuy) {
        this.maKH = maKH;
        this.ten = ten;
        this.diemTichLuy = diemTichLuy;
    }

    public void tinhDiemTichLuy() {
        System.out.println("Dang tinh diem tich luy cho khach hang...");
    }

    public String getMaKH() { return maKH; }
    public void setMaKH(String maKH) { this.maKH = maKH; }

    public LocalDate getNgayThamGia() { return ngayThamGia; }
    public void setNgayThamGia(LocalDate ngayThamGia) { this.ngayThamGia = ngayThamGia; }

    public String getSoDienThoai() { return soDienThoai; }
    public void setSoDienThoai(String soDienThoai) { this.soDienThoai = soDienThoai; }

    public String getTen() { return ten; }
    public void setTen(String ten) { this.ten = ten; }

    public int getDiemTichLuy() { return diemTichLuy; }
    public void setDiemTichLuy(int diemTichLuy) { this.diemTichLuy = diemTichLuy; }

    public boolean isTrangThai() { return trangThai; }
    public void setTrangThai(boolean trangThai) { this.trangThai = trangThai; }

    public KhuyenMai getKhuyenMai() { return khuyenMai; }
    public void setKhuyenMai(KhuyenMai khuyenMai) { this.khuyenMai = khuyenMai; }
}