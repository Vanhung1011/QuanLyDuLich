package Entities;

public class TourDaDat {
    private int ID;
    private String MaTK;
    private String MaTour;
    private String TenDK;
    private String NgayDat;
    
    // Biến phụ (không có trong bảng, dùng để hiển thị tên tour khi join bảng)
    private String TenTour; 

    public TourDaDat() { }

    public TourDaDat(int id, String maTK, String maTour, String tenDK, String ngayDat) {
        this.ID = id;
        this.MaTK = maTK;
        this.MaTour = maTour;
        this.TenDK = tenDK;
        this.NgayDat = ngayDat;
    }

    public int getID() { return ID; }
    public void setID(int id) { ID = id; }

    public String getMaTK() { return MaTK; }
    public void setMaTK(String maTK) { MaTK = maTK; }

    public String getMaTour() { return MaTour; }
    public void setMaTour(String maTour) { MaTour = maTour; }

    public String getTenDK() { return TenDK; }
    public void setTenDK(String tenDK) { TenDK = tenDK; }

    public String getNgayDat() { return NgayDat; }
    public void setNgayDat(String ngayDat) { NgayDat = ngayDat; }

    public String getTenTour() { return TenTour; }
    public void setTenTour(String tenTour) { TenTour = tenTour; }
}