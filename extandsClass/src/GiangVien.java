public class GiangVien extends NhanVien{
    public static final int DINH_MUC_GIO = 270;
    private String hocVi;
    private int soGioGianng;

    public GiangVien(String maNhanVien, String hoTen, double luongCoBan, String hocVi, int soGioGianng) {
        super(maNhanVien, hoTen, luongCoBan);
        this.hocVi = hocVi;
        this.soGioGianng = soGioGianng;
    }

    public String getHocVi() {
        return hocVi;
    }

    public int getSoGioGianng() {
        return soGioGianng;
    }

    public String giangDay(){
        return hocVi + " " + getHoTen() + " giang " + soGioGianng + " gio/nam";
    }

    public int tinhGioVuotDinhMuc(){
        if (soGioGianng > DINH_MUC_GIO){
            return soGioGianng - DINH_MUC_GIO;
        }
        else {
            return 0;
        }
    }
}
