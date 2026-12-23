import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;

/**
 * Cửa sổ chính của ứng dụng quản lý nhân sự.
 * ManHinhNhanSu LÀ MỘT JFrame: kế thừa toàn bộ khả năng của cửa sổ Swing
 * (tiêu đề, kích thước, đóng/mở...) và chỉ viết thêm phần riêng.
 */
public class ManHinhNhanSu extends JFrame {
    private static final String[] LOAI_NHAN_VIEN =
            {"Giảng viên", "Hành chính", "Kỹ thuật"};
    private static final String[] TEN_COT =
            {"Mã NV", "Họ tên", "Loại", "Lương cơ bản", "Thông tin riêng"};

    private DanhSachNhanVien danhSach;

    // Khung nhập liệu
    private JComboBox<String> cboLoai = new JComboBox<>(LOAI_NHAN_VIEN);
    private JTextField txtMa = new JTextField();
    private JTextField txtHoTen = new JTextField();
    private JTextField txtLuong = new JTextField();
    private JLabel lblRieng1 = new JLabel();
    private JTextField txtRieng1 = new JTextField();
    private JLabel lblRieng2 = new JLabel();
    private JTextField txtRieng2 = new JTextField();

    // Các nút chức năng
    private JButton btnThem = new JButton("Thêm");
    private JButton btnTangLuong = new JButton("Tăng lương");
    private JButton btnXoa = new JButton("Xóa");
    private JButton btnLamMoi = new JButton("Làm mới");

    // Bảng danh sách và thanh trạng thái
    private DefaultTableModel moHinhBang = new DefaultTableModel(TEN_COT, 0);
    private JTable bangNhanVien = new JTable(moHinhBang);
    private JLabel lblChiTiet =
            new JLabel("Chọn một dòng để xem công việc của nhân viên.");
    private JLabel lblTongHop = new JLabel();

    public ManHinhNhanSu(DanhSachNhanVien danhSach) {
        super("Quản lý nhân sự - UniversityManagement");
        this.danhSach = danhSach;

        setSize(900, 560);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        add(taoKhungNhapLieu(), BorderLayout.NORTH);
        add(taoKhungBang(), BorderLayout.CENTER);
        add(taoThanhTrangThai(), BorderLayout.SOUTH);

        ganSuKien();
        capNhatTheoLoai();
        napBang();
    }

    // ===================== YC05: khung nhập liệu =====================
    private JPanel taoKhungNhapLieu() {
        JPanel oNhap = new JPanel(new GridLayout(3, 4, 10, 6));
        oNhap.add(new JLabel("Loại nhân viên:"));
        oNhap.add(cboLoai);
        oNhap.add(new JLabel("Mã nhân viên:"));
        oNhap.add(txtMa);
        oNhap.add(new JLabel("Họ tên:"));
        oNhap.add(txtHoTen);
        oNhap.add(new JLabel("Lương cơ bản (đ):"));
        oNhap.add(txtLuong);
        oNhap.add(lblRieng1);
        oNhap.add(txtRieng1);
        oNhap.add(lblRieng2);
        oNhap.add(txtRieng2);

        JPanel hangNut = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        hangNut.add(btnThem);
        hangNut.add(btnTangLuong);
        hangNut.add(btnXoa);
        hangNut.add(btnLamMoi);

        JPanel khung = new JPanel(new BorderLayout());
        khung.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(8, 8, 0, 8),
                BorderFactory.createTitledBorder("Thông tin nhân viên")));
        khung.add(oNhap, BorderLayout.CENTER);
        khung.add(hangNut, BorderLayout.SOUTH);
        return khung;
    }

    // ===================== YC06: bảng danh sách =====================
    private JScrollPane taoKhungBang() {
        bangNhanVien.setDefaultEditor(Object.class, null);
        bangNhanVien.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        bangNhanVien.setRowHeight(24);
        bangNhanVien.getColumnModel().getColumn(1).setPreferredWidth(170);
        bangNhanVien.getColumnModel().getColumn(4).setPreferredWidth(220);

        JScrollPane cuon = new JScrollPane(bangNhanVien);
        cuon.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(0, 8, 0, 8),
                BorderFactory.createTitledBorder("Danh sách nhân viên")));
        return cuon;
    }

    private JPanel taoThanhTrangThai() {
        JPanel thanh = new JPanel(new GridLayout(2, 1));
        thanh.setBorder(BorderFactory.createEmptyBorder(0, 12, 8, 12));
        thanh.add(lblChiTiet);
        thanh.add(lblTongHop);
        return thanh;
    }

    // Nạp lại toàn bộ bảng từ danhSach
    private void napBang() {
        moHinhBang.setRowCount(0);
        for (int i = 0; i < danhSach.getSoLuong(); i++) {
            NhanVien nv = danhSach.get(i);
            moHinhBang.addRow(new Object[]{
                    nv.getMaNhanVien(),
                    nv.getHoTen(),
                    layLoai(nv),
                    dinhDangTien(nv.getLuongCoBan()),
                    layThongTinRieng(nv)
            });
        }
        lblTongHop.setText("Tổng số: " + danhSach.getSoLuong() + " nhân viên   |   "
                + "Tổng lương cơ bản: "
                + dinhDangTien(danhSach.tinhTongLuongCoBan()));
    }

    private String layLoai(NhanVien nv) {
        if (nv instanceof GiangVien) {
            return "Giảng viên";
        } else if (nv instanceof NhanVienHanhChinh) {
            return "Hành chính";
        } else if (nv instanceof NhanVienKyThuat) {
            return "Kỹ thuật";
        }
        return "Nhân viên";
    }

    private String layThongTinRieng(NhanVien nv) {
        if (nv instanceof GiangVien gv) {
            return gv.getHocVi() + ", " + gv.getSoGioGianng() + " giờ/năm";
        } else if (nv instanceof NhanVienHanhChinh hc) {
            return hc.getPhongBan();
        } else if (nv instanceof NhanVienKyThuat kt) {
            return kt.getChuyenMon() + ", " + kt.getSoCaTruc() + " ca/tháng";
        }
        return "";
    }

    private String dinhDangTien(double soTien) {
        return String.format("%,.0f đ", soTien).replace(',', '.');
    }

    // ===================== YC07: gắn sự kiện =====================
    private void ganSuKien() {
        cboLoai.addActionListener(e -> capNhatTheoLoai());
        btnThem.addActionListener(e -> themNhanVien());
        btnTangLuong.addActionListener(e -> tangLuong());
        btnXoa.addActionListener(e -> xoaNhanVien());
        btnLamMoi.addActionListener(e -> lamMoiForm());
        bangNhanVien.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                hienThiChiTiet();
            }
        });
    }

    // Đổi nhãn hai ô "thông tin riêng" theo loại nhân viên đang chọn
    private void capNhatTheoLoai() {
        int loai = cboLoai.getSelectedIndex();
        if (loai == 0) {
            lblRieng1.setText("Học vị:");
            lblRieng2.setText("Số giờ giảng/năm:");
            txtRieng2.setEnabled(true);
        } else if (loai == 1) {
            lblRieng1.setText("Phòng ban:");
            lblRieng2.setText("(không dùng)");
            txtRieng2.setText("");
            txtRieng2.setEnabled(false);
        } else {
            lblRieng1.setText("Chuyên môn:");
            lblRieng2.setText("Số ca trực/tháng:");
            txtRieng2.setEnabled(true);
        }
    }

    // ===================== YC08: thêm nhân viên =====================
    private void themNhanVien() {
        String ma = txtMa.getText().trim();
        String hoTen = txtHoTen.getText().trim();
        String rieng1 = txtRieng1.getText().trim();
        String rieng2 = txtRieng2.getText().trim();

        if (ma.isEmpty() || hoTen.isEmpty() || rieng1.isEmpty()) {
            baoLoi("Mã, họ tên và " + lblRieng1.getText().replace(":", "")
                    + " không được để trống.");
            return;
        }

        double luong;
        try {
            luong = Double.parseDouble(txtLuong.getText().trim());
        } catch (NumberFormatException ex) {
            baoLoi("Lương cơ bản phải là số, ví dụ 7000000.");
            return;
        }
        if (luong <= 0) {
            baoLoi("Lương cơ bản phải lớn hơn 0.");
            return;
        }

        NhanVien nv;
        int loai = cboLoai.getSelectedIndex();
        if (loai == 1) {
            nv = new NhanVienHanhChinh(ma, hoTen, luong, rieng1);
        } else {
            int soNguyen;
            try {
                soNguyen = Integer.parseInt(rieng2);
            } catch (NumberFormatException ex) {
                baoLoi(lblRieng2.getText().replace(":", "") + " phải là số nguyên.");
                return;
            }
            if (soNguyen < 0) {
                baoLoi(lblRieng2.getText().replace(":", "") + " không được âm.");
                return;
            }
            if (loai == 0) {
                nv = new GiangVien(ma, hoTen, luong, rieng1, soNguyen);
            } else {
                nv = new NhanVienKyThuat(ma, hoTen, luong, rieng1, soNguyen);
            }
        }

        if (!danhSach.them(nv)) {
            baoLoi("Mã nhân viên " + ma + " đã tồn tại.");
            return;
        }
        napBang();
        lamMoiForm();
        lblChiTiet.setText("Đã thêm " + hoTen + ".");
    }

    // ============ YC09, YC10: chọn dòng, tăng lương, xóa ============
    private NhanVien layNhanVienDangChon() {
        int dong = bangNhanVien.getSelectedRow();
        if (dong < 0) {
            return null;
        }
        return danhSach.get(dong);
    }

    // Gọi phương thức RIÊNG của từng lớp con
    private void hienThiChiTiet() {
        NhanVien nv = layNhanVienDangChon();
        if (nv instanceof GiangVien gv) {
            lblChiTiet.setText(gv.giangDay() + " (vượt định mức "
                    + gv.tinhGioVuotDinhMuc() + " giờ)");
        } else if (nv instanceof NhanVienHanhChinh hc) {
            lblChiTiet.setText(hc.xuLyHoSo());
        } else if (nv instanceof NhanVienKyThuat kt) {
            lblChiTiet.setText(kt.baoTri());
        }
    }

    private void tangLuong() {
        NhanVien nv = layNhanVienDangChon();
        if (nv == null) {
            baoLoi("Hãy chọn một nhân viên trong bảng.");
            return;
        }
        String nhap = JOptionPane.showInputDialog(this,
                "Tỉ lệ tăng lương cho " + nv.getHoTen() + " (%):", "5");
        if (nhap == null) {
            return;
        }
        double phanTram;
        try {
            phanTram = Double.parseDouble(nhap.trim());
        } catch (NumberFormatException ex) {
            baoLoi("Tỉ lệ phải là số.");
            return;
        }
        int dong = bangNhanVien.getSelectedRow();
        if (nv.tangLuong(phanTram)) {
            napBang();
            bangNhanVien.setRowSelectionInterval(dong, dong);
            lblChiTiet.setText("Lương mới của " + nv.getHoTen() + ": "
                    + dinhDangTien(nv.getLuongCoBan()));
        } else {
            baoLoi("Tỉ lệ tăng phải lớn hơn 0 và không quá 50%.");
        }
    }

    private void xoaNhanVien() {
        NhanVien nv = layNhanVienDangChon();
        if (nv == null) {
            baoLoi("Hãy chọn một nhân viên trong bảng.");
            return;
        }
        int traLoi = JOptionPane.showConfirmDialog(this,
                "Xóa nhân viên " + nv.getMaNhanVien() + " - " + nv.getHoTen() + "?",
                "Xác nhận xóa", JOptionPane.YES_NO_OPTION);
        if (traLoi == JOptionPane.YES_OPTION) {
            danhSach.xoaTheoMa(nv.getMaNhanVien());
            napBang();
            lblChiTiet.setText("Đã xóa " + nv.getHoTen() + ".");
        }
    }

    private void lamMoiForm() {
        txtMa.setText("");
        txtHoTen.setText("");
        txtLuong.setText("");
        txtRieng1.setText("");
        txtRieng2.setText("");
        bangNhanVien.clearSelection();
        txtMa.requestFocus();
    }

    private void baoLoi(String thongBao) {
        JOptionPane.showMessageDialog(this, thongBao, "Lỗi nhập liệu",
                JOptionPane.ERROR_MESSAGE);
    }
}