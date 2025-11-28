package Entities;
public class TaiKhoan {
    private String MaTK, MatKhau, VaiTro;
    public TaiKhoan() {}
    public TaiKhoan(String MaTK, String MatKhau, String VaiTro) {
        this.MaTK = MaTK; this.MatKhau = MatKhau; this.VaiTro = VaiTro;
    }
    public String getMaTK() { return MaTK; } public void setMaTK(String MaTK) { this.MaTK = MaTK; }
    public String getMatKhau() { return MatKhau; } public void setMatKhau(String MatKhau) { this.MatKhau = MatKhau; }
    public String getVaiTro() { return VaiTro; } public void setVaiTro(String VaiTro) { this.VaiTro = VaiTro; }
    @Override public String toString() { return MaTK; }
}