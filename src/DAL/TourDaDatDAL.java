package DAL;
import Entities.TourDaDat;
import Tools.DBUtils;
import java.sql.*;
import java.util.ArrayList;

public class TourDaDatDAL {
    // Lấy danh sách tour đã đặt theo User (Có kèm tên tour)
    public ArrayList<TourDaDat> getByUser(String user) {
        ArrayList<TourDaDat> list = new ArrayList<>();
        // Join bảng Tour để lấy TenTour hiển thị
        String sql = "SELECT tdd.*, t.TenTour FROM TourDaDat tdd JOIN Tour t ON tdd.MaTour = t.MaTour WHERE MaTK=?";
        
        try (Connection con = DBUtils.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, user);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                TourDaDat t = new TourDaDat(rs.getInt("ID"), rs.getString("MaTK"), rs.getString("MaTour"), 
                                            rs.getString("TenDK"), rs.getString("NgayDat"));
                t.setTenTour(rs.getString("TenTour")); // Set thêm tên tour để hiển thị
                list.add(t);
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    public boolean insert(TourDaDat t) {
        String sql = "INSERT INTO TourDaDat(MaTK, MaTour, TenDK, NgayDat) VALUES(?,?,?,?)";
        try (Connection con = DBUtils.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, t.getMaTK()); ps.setString(2, t.getMaTour());
            ps.setString(3, t.getTenDK()); ps.setString(4, t.getNgayDat());
            return ps.executeUpdate() > 0;
        } catch (Exception e) { return false; }
    }
    
    public boolean delete(int id) {
        try (Connection con = DBUtils.getConnection(); PreparedStatement ps = con.prepareStatement("DELETE FROM TourDaDat WHERE ID=?")) {
            ps.setInt(1, id); return ps.executeUpdate() > 0;
        } catch (Exception e) { return false; }
    }
}