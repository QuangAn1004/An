public class BanAn {
    private String maBan;
    private String moTa;
    private boolean trangThai;
    private int tang;
    private String viTri;
    private LoaiBan loaiBan; // Moi quan he 1-n voi LoaiBan

    public BanAn() {}

    public String getMaBan() { return maBan; }
    public void setMaBan(String maBan) { this.maBan = maBan; }

    public String getMoTa() { return moTa; }
    public void setMoTa(String moTa) { this.moTa = moTa; }

    public boolean isTrangThai() { return trangThai; }
    public void setTrangThai(boolean trangThai) { this.trangThai = trangThai; }

    public int getTang() { return tang; }
    public void setTang(int tang) { this.tang = tang; }

    public String getViTri() { return viTri; }
    public void setViTri(String viTri) { this.viTri = viTri; }

    public LoaiBan getLoaiBan() { return loaiBan; }
    public void setLoaiBan(LoaiBan loaiBan) { this.loaiBan = loaiBan; }
}