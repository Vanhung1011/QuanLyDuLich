package DAL;
import Entities.Xe;
import Tools.DBUtils;
import java.sql.*;
import java.util.ArrayList;

public class XeDAL {
    public ArrayList<Xe> getAll() {
        ArrayList<Xe> list = new ArrayList<>();
        try (Connection con = DBUtils.getConnection(); ResultSet rs = con.createStatement().executeQuery("SELECT * FROM Xe")) {
            while (rs.next()) list.add(new Xe(rs.getString("MaXe"), rs.getString("BienSo"), rs.getString("LoaiXe")));
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    public boolean insert(Xe x) {
        try (Connection con = DBUtils.getConnection(); PreparedStatement ps = con.prepareStatement("INSERT INTO Xe VALUES(?,?,?)")) {
            ps.setString(1, x.getMaXe()); ps.setString(2, x.getBienSo()); ps.setString(3, x.getLoaiXe());
            return ps.executeUpdate() > 0;
        } catch (Exception e) { return false; }
    }

    public boolean update(Xe x) {
        try (Connection con = DBUtils.getConnection(); PreparedStatement ps = con.prepareStatement("UPDATE Xe SET BienSo=?, LoaiXe=? WHERE MaXe=?")) {
            ps.setString(1, x.getBienSo()); ps.setString(2, x.getLoaiXe()); ps.setString(3, x.getMaXe());
            return ps.executeUpdate() > 0;
        } catch (Exception e) { return false; }
    }

    public boolean delete(String maXe) {
        try (Connection con = DBUtils.getConnection(); PreparedStatement ps = con.prepareStatement("DELETE FROM Xe WHERE MaXe=?")) {
            ps.setString(1, maXe); return ps.executeUpdate() > 0;
        } catch (Exception e) { return false; }
    }
}