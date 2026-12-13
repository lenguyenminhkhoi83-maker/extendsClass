public class QuanLyNhanSu {
    public static void main(String[] args) {
        GiangVien gv1 = new GiangVien("GV000001", "Nguyen Thanh Son", 9500000, "TS.", 270);
        GiangVien gv2 = new GiangVien("GV000002", "Tran Minh Khoa", 8000000, "ThS.", 300);
        NhanVienHanhChinh nv1 = new NhanVienHanhChinh("NV000001", "Le Thi Hoa", 7000000, "Phong Dao tao");
        NhanVienKyThuat nv2 = new NhanVienKyThuat("KT000001", "Vo Van Hung", 6500000, "Mang may tinh", 12);

        System.out.println("--- 1. Thong tin chung (ke thua tu NhanVien) ---");
        gv1.hienThiThongTin();
        gv2.hienThiThongTin();
        nv1.hienThiThongTin();
        nv2.hienThiThongTin();

        System.out.println("--- 2. Cong viec rieng ---");
        System.out.println(gv1.giangDay());
        System.out.println(gv2.giangDay() + ", vuot " + gv2.tinhGioVuotDinhMuc() + " gio");
        System.out.println(nv1.xuLyHoSo());
        System.out.println(nv2.baoTri());

        System.out.println("--- 3. Tang luong (viet mot lan o NhanVien) ---");
        System.out.println("Tang 5% cho Son: " + gv1.tangLuong(5));
        System.out.println("Tang 80% cho Khoa: " + gv2.tangLuong(80));
        gv1.hienThiThongTin();
        gv2.hienThiThongTin();

        System.out.println("--- 4. Chuoi ke thua ---");
        System.out.println(gv1.getClass().getSimpleName() + " -> " + gv1.getClass().getSuperclass());
    }
}
