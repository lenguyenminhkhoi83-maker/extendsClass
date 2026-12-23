import java.util.ArrayList;

/**
 * Lưu trữ và quản lý danh sách nhân viên (không phụ thuộc giao diện).
 * Kiểu phần tử là NhanVien nên chứa được mọi lớp con: GiangVien,
 * NhanVienHanhChinh, NhanVienKyThuat.
 */
public class DanhSachNhanVien {
    private ArrayList<NhanVien> danhSach = new ArrayList<>();

    // Thêm nhân viên; từ chối nếu null hoặc trùng mã
    public boolean them(NhanVien nv) {
        if (nv == null || timTheoMa(nv.getMaNhanVien()) != null) {
            return false;
        }
        danhSach.add(nv);
        return true;
    }

    // Tìm theo mã, không phân biệt hoa thường; không thấy trả về null
    public NhanVien timTheoMa(String ma) {
        for (NhanVien nv : danhSach) {
            if (nv.getMaNhanVien().equalsIgnoreCase(ma)) {
                return nv;
            }
        }
        return null;
    }

    public boolean xoaTheoMa(String ma) {
        NhanVien nv = timTheoMa(ma);
        if (nv == null) {
            return false;
        }
        danhSach.remove(nv);
        return true;
    }

    public int getSoLuong() {
        return danhSach.size();
    }

    public NhanVien get(int viTri) {
        return danhSach.get(viTri);
    }

    public double tinhTongLuongCoBan() {
        double tong = 0;
        for (NhanVien nv : danhSach) {
            tong = tong + nv.getLuongCoBan();
        }
        return tong;
    }
}