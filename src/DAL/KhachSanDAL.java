package DAL;
import Entities.KhachSan;
import Tools.DBUtils;
import java.sql.*;
import java.util.ArrayList;

public class KhachSanDAL {
    public ArrayList<KhachSan> getAll() {
        ArrayList<KhachSan> list = new ArrayList<>();
        try (Connection con = DBUtils.getConnection(); ResultSet rs = con.createStatement().executeQuery("SELECT * FROM KhachSan")) {
            while (rs.next()) list.add(new KhachSan(rs.getString("MaKS"), rs.getString("TenKS"), rs.getString("DiaDiem")));
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    public boolean insert(KhachSan ks) {
        try (Connection con = DBUtils.getConnection(); PreparedStatement ps = con.prepareStatement("INSERT INTO KhachSan VALUES(?,?,?)")) {
            ps.setString(1, ks.getMaKS()); ps.setString(2, ks.getTenKS()); ps.setString(3, ks.getDiaDiem());
            return ps.executeUpdate() > 0;
        } catch (Exception e) { return false; }
    }

    public boolean update(KhachSan ks) {
        try (Connection con = DBUtils.getConnection(); PreparedStatement ps = con.prepareStatement("UPDATE KhachSan SET TenKS=?, DiaDiem=? WHERE MaKS=?")) {
            ps.setString(1, ks.getTenKS()); ps.setString(2, ks.getDiaDiem()); ps.setString(3, ks.getMaKS());
            return ps.executeUpdate() > 0;
        } catch (Exception e) { return false; }
    }

    public boolean delete(String maKS) {
        try (Connection con = DBUtils.getConnection(); PreparedStatement ps = con.prepareStatement("DELETE FROM KhachSan WHERE MaKS=?")) {
            ps.setString(1, maKS); return ps.executeUpdate() > 0;
        } catch (Exception e) { return false; }
    }
}