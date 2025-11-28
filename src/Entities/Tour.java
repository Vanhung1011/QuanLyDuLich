package Entities;

public class Tour {
    private String MaTour;
    private String TenTour;
    private String ThoiGian;
    private String DiaDiem;
    private String MaXe;
    private String MaKS;

    public Tour() { }

    public Tour(String maTour, String tenTour, String thoiGian, String diaDiem, String maXe, String maKS) {
        this.MaTour = maTour;
        this.TenTour = tenTour;
        this.ThoiGian = thoiGian;
        this.DiaDiem = diaDiem;
        this.MaXe = maXe;
        this.MaKS = maKS;
    }

    public String getMaTour() { return MaTour; }
    public void setMaTour(String maTour) { MaTour = maTour; }

    public String getTenTour() { return TenTour; }
    public void setTenTour(String tenTour) { TenTour = tenTour; }

    public String getThoiGian() { return ThoiGian; }
    public void setThoiGian(String thoiGian) { ThoiGian = thoiGian; }

    public String getDiaDiem() { return DiaDiem; }
    public void setDiaDiem(String diaDiem) { DiaDiem = diaDiem; }

    public String getMaXe() { return MaXe; }
    public void setMaXe(String maXe) { MaXe = maXe; }

    public String getMaKS() { return MaKS; }
    public void setMaKS(String maKS) { MaKS = maKS; }

    @Override
    public String toString() { return TenTour; }
}