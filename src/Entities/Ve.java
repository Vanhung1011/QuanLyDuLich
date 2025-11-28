package Entities;

public class Ve {
    private String MaVe;
    private String ThoiGian; // Ngày đặt
    private float GiaVe;
    private String MaTour;
    private String MaNV;
    private String MaTK;

    public Ve() { }

    public Ve(String maVe, String thoiGian, float giaVe, String maTour, String maNV, String maTK) {
        this.MaVe = maVe;
        this.ThoiGian = thoiGian;
        this.GiaVe = giaVe;
        this.MaTour = maTour;
        this.MaNV = maNV;
        this.MaTK = maTK;
    }

    public String getMaVe() { return MaVe; }
    public void setMaVe(String maVe) { MaVe = maVe; }

    public String getThoiGian() { return ThoiGian; }
    public void setThoiGian(String thoiGian) { ThoiGian = thoiGian; }

    public float getGiaVe() { return GiaVe; }
    public void setGiaVe(float giaVe) { GiaVe = giaVe; }

    public String getMaTour() { return MaTour; }
    public void setMaTour(String maTour) { MaTour = maTour; }

    public String getMaNV() { return MaNV; }
    public void setMaNV(String maNV) { MaNV = maNV; }

    public String getMaTK() { return MaTK; }
    public void setMaTK(String maTK) { MaTK = maTK; }
    
}



