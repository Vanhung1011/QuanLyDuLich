package DAL;
import Entities.Ve;
import Tools.DBUtils;
import java.sql.*;
import java.util.ArrayList;

public class VeDAL {
    public ArrayList<Ve> getAll() {
        ArrayList<Ve> list = new ArrayList<>();
        try (Connection con = DBUtils.getConnection(); ResultSet rs = con.createStatement().executeQuery("SELECT * FROM Ve")) {
            while (rs.next()) list.add(new Ve(rs.getString("MaVe"), rs.getString("ThoiGian"), rs.getFloat("GiaVe"), 
                    rs.getString("MaTour"), rs.getString("MaNV"), rs.getString("MaTK")));
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    public boolean insert(Ve v) {
        try (Connection con = DBUtils.getConnection(); PreparedStatement ps = con.prepareStatement("INSERT INTO Ve VALUES(?,?,?,?,?,?)")) {
            ps.setString(1, v.getMaVe()); ps.setString(2, v.getThoiGian()); ps.setFloat(3, v.getGiaVe());
            ps.setString(4, v.getMaTour()); ps.setString(5, v.getMaNV()); ps.setString(6, v.getMaTK());
            return ps.executeUpdate() > 0;
        } catch (Exception e) { return false; }
    }

    public boolean delete(String maVe) {
        try (Connection con = DBUtils.getConnection(); PreparedStatement ps = con.prepareStatement("DELETE FROM Ve WHERE MaVe=?")) {
            ps.setString(1, maVe); return ps.executeUpdate() > 0;
        } catch (Exception e) { return false; }
    }
    // Update nếu cần...
    public boolean update(Ve v) {
        String sql = "UPDATE Ve SET ThoiGian=?, GiaVe=?, MaTour=?, MaNV=?, MaTK=? WHERE MaVe=?";
        try (Connection con = DBUtils.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, v.getThoiGian());
            ps.setFloat(2, v.getGiaVe());
            ps.setString(3, v.getMaTour());
            ps.setString(4, v.getMaNV());
            ps.setString(5, v.getMaTK());
            ps.setString(6, v.getMaVe()); // Điều kiện WHERE
            return ps.executeUpdate() > 0;
        } catch (Exception e) { 
            e.printStackTrace(); return false; 
        }
    }
}