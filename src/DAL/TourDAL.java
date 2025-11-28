package DAL;
import Entities.Tour;
import Tools.DBUtils;
import java.sql.*;
import java.util.ArrayList;

public class TourDAL {
    public ArrayList<Tour> getAll() {
        ArrayList<Tour> list = new ArrayList<>();
        try (Connection con = DBUtils.getConnection(); ResultSet rs = con.createStatement().executeQuery("SELECT * FROM Tour")) {
            while (rs.next()) list.add(new Tour(rs.getString("MaTour"), rs.getString("TenTour"), rs.getString("ThoiGian"), 
                    rs.getString("DiaDiem"), rs.getString("MaXe"), rs.getString("MaKS")));
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    // Lấy thông tin 1 tour để hiển thị khi đặt
    public Tour getById(String maTour) {
        try (Connection con = DBUtils.getConnection(); PreparedStatement ps = con.prepareStatement("SELECT * FROM Tour WHERE MaTour=?")) {
            ps.setString(1, maTour);
            ResultSet rs = ps.executeQuery();
            if(rs.next()) return new Tour(rs.getString("MaTour"), rs.getString("TenTour"), rs.getString("ThoiGian"), 
                    rs.getString("DiaDiem"), rs.getString("MaXe"), rs.getString("MaKS"));
        } catch (Exception e) { e.printStackTrace(); }
        return null;
    }

    // Tìm kiếm tour (cho User)
    public ArrayList<Tour> search(String keyword) {
        ArrayList<Tour> list = new ArrayList<>();
        String sql = "SELECT * FROM Tour WHERE TenTour LIKE ?";
        try (Connection con = DBUtils.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(new Tour(rs.getString("MaTour"), rs.getString("TenTour"), rs.getString("ThoiGian"), 
                    rs.getString("DiaDiem"), rs.getString("MaXe"), rs.getString("MaKS")));
        } catch (Exception e) {}
        return list;
    }

    public boolean insert(Tour t) {
        try (Connection con = DBUtils.getConnection(); PreparedStatement ps = con.prepareStatement("INSERT INTO Tour VALUES(?,?,?,?,?,?)")) {
            ps.setString(1, t.getMaTour()); ps.setString(2, t.getTenTour()); ps.setString(3, t.getThoiGian());
            ps.setString(4, t.getDiaDiem()); ps.setString(5, t.getMaXe()); ps.setString(6, t.getMaKS());
            return ps.executeUpdate() > 0;
        } catch (Exception e) { return false; }
    }
    // Update, Delete tương tự (bạn tự thêm nếu cần, hoặc copy logic từ các file trên)
    public boolean delete(String maTour) {
        try (Connection con = DBUtils.getConnection(); PreparedStatement ps = con.prepareStatement("DELETE FROM Tour WHERE MaTour=?")) {
            ps.setString(1, maTour); return ps.executeUpdate() > 0;
        } catch (Exception e) { return false; }
    }
    
    public boolean update(Tour t) {
        try (Connection con = DBUtils.getConnection(); PreparedStatement ps = con.prepareStatement("UPDATE Tour SET TenTour=?, ThoiGian=?, DiaDiem=?, MaXe=?, MaKS=? WHERE MaTour=?")) {
            ps.setString(1, t.getTenTour()); ps.setString(2, t.getThoiGian()); ps.setString(3, t.getDiaDiem());
            ps.setString(4, t.getMaXe()); ps.setString(5, t.getMaKS()); ps.setString(6, t.getMaTour());
            return ps.executeUpdate() > 0;
        } catch (Exception e) { return false; }
    }
}