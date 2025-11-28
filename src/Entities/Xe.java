package Entities;

public class Xe {
    private String MaXe;
    private String BienSo;
    private String LoaiXe;

    public Xe() { }

    public Xe(String maXe, String bienSo, String loaiXe) {
        this.MaXe = maXe;
        this.BienSo = bienSo;
        this.LoaiXe = loaiXe;
    }

    public String getMaXe() { return MaXe; }
    public void setMaXe(String maXe) { MaXe = maXe; }

    public String getBienSo() { return BienSo; }
    public void setBienSo(String bienSo) { BienSo = bienSo; }

    public String getLoaiXe() { return LoaiXe; }
    public void setLoaiXe(String loaiXe) { LoaiXe = loaiXe; }

    @Override
    public String toString() { return LoaiXe + " (" + BienSo + ")"; }
}