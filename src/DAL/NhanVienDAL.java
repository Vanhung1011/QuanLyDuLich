package DAL;
import Entities.NhanVien;
import Tools.DBUtils;
import java.sql.*;
import java.util.ArrayList;

public class NhanVienDAL {
    public ArrayList<NhanVien> getAll() {
        ArrayList<NhanVien> list = new ArrayList<>();
        try (Connection con = DBUtils.getConnection(); ResultSet rs = con.createStatement().executeQuery("SELECT * FROM NhanVien")) {
            while (rs.next()) {
                list.add(new NhanVien(
                    rs.getString("MaNV"), rs.getString("TenNV"), rs.getString("SDT"),
                    rs.getString("DiaChi"), rs.getString("NgaySinh"), rs.getString("GioiTinh"), rs.getString("Email")
                ));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    public boolean insert(NhanVien nv) {
        String sql = "INSERT INTO NhanVien VALUES(?,?,?,?,?,?,?)";
        try (Connection con = DBUtils.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nv.getMaNV()); ps.setString(2, nv.getTenNV()); ps.setString(3, nv.getSDT());
            ps.setString(4, nv.getDiaChi()); ps.setString(5, nv.getNgaySinh()); ps.setString(6, nv.getGioiTinh());
            ps.setString(7, nv.getEmail());
            return ps.executeUpdate() > 0;
        } catch (Exception e) { return false; }
    }

    public boolean update(NhanVien nv) {
        String sql = "UPDATE NhanVien SET TenNV=?, SDT=?, DiaChi=?, NgaySinh=?, GioiTinh=?, Email=? WHERE MaNV=?";
        try (Connection con = DBUtils.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nv.getTenNV()); ps.setString(2, nv.getSDT()); ps.setString(3, nv.getDiaChi());
            ps.setString(4, nv.getNgaySinh()); ps.setString(5, nv.getGioiTinh()); ps.setString(6, nv.getEmail());
            ps.setString(7, nv.getMaNV());
            return ps.executeUpdate() > 0;
        } catch (Exception e) { return false; }
    }

    public boolean delete(String maNV) {
        try (Connection con = DBUtils.getConnection(); PreparedStatement ps = con.prepareStatement("DELETE FROM NhanVien WHERE MaNV=?")) {
            ps.setString(1, maNV); return ps.executeUpdate() > 0;
        } catch (Exception e) { return false; }
    }
}