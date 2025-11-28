package DAL;
import Entities.TaiKhoan;
import Tools.DBUtils;
import java.sql.*;
import java.util.ArrayList;

public class TaiKhoanDAL {
    // Kiểm tra đăng nhập (Quan trọng nhất)
    public TaiKhoan checkLogin(String user, String pass) {
        try (Connection con = DBUtils.getConnection(); 
             PreparedStatement ps = con.prepareStatement("SELECT * FROM TaiKhoan WHERE MaTK=? AND MatKhau=?")) {
            ps.setString(1, user);
            ps.setString(2, pass);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new TaiKhoan(rs.getString("MaTK"), rs.getString("MatKhau"), rs.getString("VaiTro"));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return null;
    }

    // Lấy tất cả tài khoản
    public ArrayList<TaiKhoan> getAll() {
        ArrayList<TaiKhoan> list = new ArrayList<>();
        String sql = "SELECT * FROM TaiKhoan";
        try (Connection con = DBUtils.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new TaiKhoan(rs.getString("MaTK"), rs.getString("MatKhau"), rs.getString("VaiTro")));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    public boolean insert(TaiKhoan tk) {
        String sql = "INSERT INTO TaiKhoan VALUES(?,?,?)";
        try (Connection con = DBUtils.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, tk.getMaTK());
            ps.setString(2, tk.getMatKhau());
            ps.setString(3, tk.getVaiTro());
            return ps.executeUpdate() > 0;
        } catch (Exception e) { return false; }
    }

    public boolean update(TaiKhoan tk) {
        String sql = "UPDATE TaiKhoan SET MatKhau=?, VaiTro=? WHERE MaTK=?";
        try (Connection con = DBUtils.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, tk.getMatKhau());
            ps.setString(2, tk.getVaiTro());
            ps.setString(3, tk.getMaTK());
            return ps.executeUpdate() > 0;
        } catch (Exception e) { return false; }
    }

    public boolean delete(String maTK) {
        String sql = "DELETE FROM TaiKhoan WHERE MaTK=?";
        try (Connection con = DBUtils.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, maTK);
            return ps.executeUpdate() > 0;
        } catch (Exception e) { return false; }
    }
}