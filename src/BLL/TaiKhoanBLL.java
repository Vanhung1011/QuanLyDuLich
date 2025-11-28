package BLL;

import DAL.TaiKhoanDAL;
import Entities.TaiKhoan;
import java.util.ArrayList;
import java.util.Vector;
import javax.swing.ComboBoxModel;
import javax.swing.DefaultComboBoxModel;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;

public class TaiKhoanBLL {
    
    private static TaiKhoanDAL dal = new TaiKhoanDAL();

    // =======================================================
    // 1. CÁC HÀM HIỂN THỊ GIAO DIỆN (GUI gọi để đổ dữ liệu)
    // =======================================================

    // Hiển thị bảng Admin
    public static TableModel show1() {
        ArrayList<TaiKhoan> list = dal.getAll();
        String[] columnNames = {"Tên đăng nhập", "Mật khẩu", "Vai trò"};
        Vector<String> cols = new Vector<>();
        for(String s : columnNames) cols.add(s);
        
        Vector<Vector<String>> data = new Vector<>();
        for (TaiKhoan tk : list) {
            if (tk.getVaiTro().equalsIgnoreCase("Admin")) {
                Vector<String> row = new Vector<>();
                row.add(tk.getMaTK());
                row.add(tk.getMatKhau());
                row.add(tk.getVaiTro());
                data.add(row);
            }
        }
        return new DefaultTableModel(data, cols);
    }

    // Hiển thị bảng User
    public static TableModel show2() {
        ArrayList<TaiKhoan> list = dal.getAll();
        String[] columnNames = {"Tên đăng nhập", "Mật khẩu", "Vai trò"};
        Vector<String> cols = new Vector<>();
        for(String s : columnNames) cols.add(s);
        
        Vector<Vector<String>> data = new Vector<>();
        for (TaiKhoan tk : list) {
            if (tk.getVaiTro().equalsIgnoreCase("User")) {
                Vector<String> row = new Vector<>();
                row.add(tk.getMaTK());
                row.add(tk.getMatKhau());
                row.add(tk.getVaiTro());
                data.add(row);
            }
        }
        return new DefaultTableModel(data, cols);
    }
    
    // Đổ dữ liệu vào ComboBox
    public static ComboBoxModel<String> cbb_show() {
        ArrayList<TaiKhoan> list = dal.getAll();
        Vector<String> items = new Vector<>();
        for (TaiKhoan tk : list) {
            if (tk.getVaiTro().equalsIgnoreCase("User")) {
                items.add(tk.getMaTK());
            }
        }
        return new DefaultComboBoxModel<>(items);
    }

    // =======================================================
    // 2. CÁC HÀM XỬ LÝ NGHIỆP VỤ (GUI gọi khi bấm nút)
    // =======================================================

    // Kiểm tra đăng nhập
    public static TaiKhoan checkLogin(String user, String pass) {
        if(user.isEmpty() || pass.isEmpty()) return null;
        return dal.checkLogin(user, pass);
    }
    
    // Thêm tài khoản mới
    public static boolean insert(TaiKhoan tk) {
        // Có thể thêm logic kiểm tra: Mật khẩu phải dài hơn 3 ký tự...
        if (tk.getMatKhau().length() < 1) return false; 
        return dal.insert(tk);
    }

    // Xóa tài khoản
    public static boolean delete(String maTK) {
        // Có thể thêm logic kiểm tra: Không cho xóa admin chính...
        if(maTK.equals("admin")) return false;
        return dal.delete(maTK);
    }

    // Cập nhật tài khoản (Sửa mật khẩu) 
    public static boolean update(TaiKhoan tk) {
        // Gọi xuống DAL để thực hiện lệnh UPDATE SQL
        return dal.update(tk);
    }
}

