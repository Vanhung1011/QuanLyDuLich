package Entities;

public class NhanVien {
    private String MaNV;
    private String TenNV;
    private String SDT;
    private String DiaChi;
    private String NgaySinh;
    private String GioiTinh;
    private String Email;

    public NhanVien() { }

    public NhanVien(String maNV, String tenNV, String sdt, String diaChi, String ngaySinh, String gioiTinh, String email) {
        this.MaNV = maNV;
        this.TenNV = tenNV;
        this.SDT = sdt;
        this.DiaChi = diaChi;
        this.NgaySinh = ngaySinh;
        this.GioiTinh = gioiTinh;
        this.Email = email;
    }

    public String getMaNV() { return MaNV; }
    public void setMaNV(String maNV) { MaNV = maNV; }

    public String getTenNV() { return TenNV; }
    public void setTenNV(String tenNV) { TenNV = tenNV; }

    public String getSDT() { return SDT; }
    public void setSDT(String sdt) { SDT = sdt; }

    public String getDiaChi() { return DiaChi; }
    public void setDiaChi(String diaChi) { DiaChi = diaChi; }

    public String getNgaySinh() { return NgaySinh; }
    public void setNgaySinh(String ngaySinh) { NgaySinh = ngaySinh; }

    public String getGioiTinh() { return GioiTinh; }
    public void setGioiTinh(String gioiTinh) { GioiTinh = gioiTinh; }

    public String getEmail() { return Email; }
    public void setEmail(String email) { Email = email; }

    @Override
    public String toString() { return TenNV; }
}