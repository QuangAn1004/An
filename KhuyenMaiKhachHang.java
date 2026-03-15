public class KhuyenMaiKhachHang {
    private KhachHang khachHang;
    private KhuyenMai khuyenMai;

    public KhuyenMaiKhachHang() {}

    public KhuyenMaiKhachHang(KhachHang khachHang, KhuyenMai khuyenMai) {
        this.khachHang = khachHang;
        this.khuyenMai = khuyenMai;
    }

    public KhachHang getKhachHang() { return khachHang; }
    public void setKhachHang(KhachHang khachHang) { this.khachHang = khachHang; }

    public KhuyenMai getKhuyenMai() { return khuyenMai; }
    public void setKhuyenMai(KhuyenMai khuyenMai) { this.khuyenMai = khuyenMai; }
}