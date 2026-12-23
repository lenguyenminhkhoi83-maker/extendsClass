import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Điểm khởi động ứng dụng quản lý nhân sự có giao diện đồ họa.
 */
public class UngDungNhanSu {
    public static void main(String[] args) {
        DanhSachNhanVien danhSach = taoDuLieuMau();

        // Giao diện Swing được tạo trên luồng giao diện (Event Dispatch Thread)
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
            } catch (Exception e) {
                // Không đặt được giao diện Nimbus thì dùng giao diện mặc định
            }
            ManHinhNhanSu manHinh = new ManHinhNhanSu(danhSach);
            manHinh.setVisible(true);
        });
    }

    public static DanhSachNhanVien taoDuLieuMau() {
        DanhSachNhanVien ds = new DanhSachNhanVien();
        ds.them(new GiangVien("GV000001", "Nguyen Thanh Son", 9500000, "TS.", 270));
        ds.them(new GiangVien("GV000002", "Tran Minh Khoa", 8000000, "ThS.", 300));
        ds.them(new NhanVienHanhChinh("NV000001", "Le Thi Hoa", 7000000,
                "Phong Dao tao"));
        ds.them(new NhanVienKyThuat("KT000001", "Vo Van Hung", 6500000,
                "Mang may tinh", 12));
        return ds;
    }
}