package Entities;
public class KhachSan {
    private String MaKS, TenKS, DiaDiem;
    public KhachSan() {}
    public KhachSan(String MaKS, String TenKS, String DiaDiem) {
        this.MaKS = MaKS; this.TenKS = TenKS; this.DiaDiem = DiaDiem;
    }
    public String getMaKS() { return MaKS; } public void setMaKS(String MaKS) { this.MaKS = MaKS; }
    public String getTenKS() { return TenKS; } public void setTenKS(String TenKS) { this.TenKS = TenKS; }
    public String getDiaDiem() { return DiaDiem; } public void setDiaDiem(String DiaDiem) { this.DiaDiem = DiaDiem; }
    @Override public String toString() { return TenKS; }
}