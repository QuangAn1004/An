public class Main {
    public static void main(String[] args) {
        // 1. Test LoaiBan va BanAn
        LoaiBan loaiVIP = new LoaiBan("VIP01", "Ban VIP Goc Cua So", 4);

        BanAn banSo1 = new BanAn();
        banSo1.setMaBan("B01");
        banSo1.setMoTa("Ban sach se, view ngam pho");
        banSo1.setTrangThai(true);
        banSo1.setTang(2);
        banSo1.setViTri("Goc trai ban cong");
        banSo1.setLoaiBan(loaiVIP);

        System.out.println("--- CHI TIET DAT BAN ---");
        System.out.println("Ma Ban: " + banSo1.getMaBan());
        System.out.println("Vi tri: Tang " + banSo1.getTang() + " - " + banSo1.getViTri());
        
        // Goi day chuyen tu Ban An -> Loai Ban
        System.out.println("Loai ban: " + banSo1.getLoaiBan().getTenLB());
        System.out.println("So ghe ngoi toi da: " + banSo1.getLoaiBan().getSoGhe() + " nguoi");
        System.out.println();

        // 2. Test KhachHang, KhuyenMai va KhuyenMaiKhachHang
        KhachHang kh1 = new KhachHang("KH001", "Nguyen Van A", 500);
        
        // Da sua don vi tien te thanh VND
        KhuyenMai kmGiam10k = new KhuyenMai("KM10K", "Giam 10.000 VND", 10000.0); 
        
        // Tao moi quan he giua Khach Hang va Khuyen Mai (Lop trung gian)
        KhuyenMaiKhachHang luuTruKM = new KhuyenMaiKhachHang(kh1, kmGiam10k);

        System.out.println("--- THONG TIN KHUYEN MAI CUA KHACH HANG ---");
        System.out.println("Ten Khach Hang: " + luuTruKM.getKhachHang().getTen());
        System.out.println("Diem hien co: " + luuTruKM.getKhachHang().getDiemTichLuy());
        System.out.println("Duoc ap dung: " + luuTruKM.getKhuyenMai().getTenKM());
        System.out.println("Gia tri giam: " + luuTruKM.getKhuyenMai().getGiaTriKM() + " VND");
    }
}