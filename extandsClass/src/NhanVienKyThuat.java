public class NhanVienKyThuat extends NhanVien{
    private String chuyenMon;
    private int soCaTruc;

    public NhanVienKyThuat(String maNhanVien, String hoTen, double luongCoBan, String chuyenMon, int soCaTruc) {
        super(maNhanVien, hoTen, luongCoBan);
        this.chuyenMon = chuyenMon;
        this.soCaTruc = soCaTruc;
    }

    public String getChuyenMon() {
        return chuyenMon;
    }

    public int getSoCaTruc() {
        return soCaTruc;
    }

    public String baoTri(){
        return getHoTen() + " (" + chuyenMon + ") truc " + soCaTruc + " ca/thang";
    }

    public boolean themCaTruc(int soCa){
        if (soCa <= 0){
            return false;
        }
        else {
            this.soCaTruc += soCa;
            return true;
        }
    }
}
