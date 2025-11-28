package BLL;

import DAL.NhanVienDAL;
import Entities.NhanVien;
import java.util.ArrayList;
import java.util.Vector;
import javax.swing.DefaultComboBoxModel;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;

public class NhanVienBLL {
    // Giữ nguyên static để phù hợp với cách bạn đang gọi show()/cbb_show()
    private static NhanVienDAL dal = new NhanVienDAL(); 
    
    // --- 1. HÀM HIỂN THỊ DỮ LIỆU BẢNG (User's original show()) ---
    public static TableModel show() {
        ArrayList<NhanVien> list = dal.getAll();
        String[] columnNames = {"Mã NV", "Tên nhân viên", "SĐT", "Địa chỉ", "Ngày sinh", "Giới tính", "Email"};
        
        Vector<String> cols = new Vector<>();
        for(String s : columnNames) cols.add(s);

        Vector<Vector<String>> data = new Vector<>();
        for (NhanVien nv : list) {
            Vector<String> row = new Vector<>();
            row.add(nv.getMaNV());
            row.add(nv.getTenNV());
            row.add(nv.getSDT());
            row.add(nv.getDiaChi());
            row.add(nv.getNgaySinh());
            row.add(nv.getGioiTinh());
            row.add(nv.getEmail());
            data.add(row);
        }
        return new DefaultTableModel(data, cols);
    }

    // --- 2. HÀM HIỂN THỊ CHO COMBOBOX (Fix lỗi Raw Type) ---
    public static DefaultComboBoxModel<String> cbb_show() { // Dùng Generics <String> để fix warning
        ArrayList<NhanVien> list = dal.getAll();
        Vector<String> items = new Vector<>();
        for (NhanVien nv : list) {
            items.add(nv.getMaNV());
        }
        return new DefaultComboBoxModel<>(items); // Thêm <> để fix Raw Type
    }

    // --- 3. HÀM LẤY TOÀN BỘ DANH SÁCH (Dùng cho các BLL/Hàm khác) ---
    public static ArrayList<NhanVien> getAll() {
        return dal.getAll();
    }
    
    // --- 4. HÀM CRUD (Bổ sung đầy đủ cho AdminUI) ---

    public static boolean insert(NhanVien nv) {
        // BLL validation logic (ví dụ: kiểm tra trùng mã) có thể được thêm vào đây
        return dal.insert(nv);
    }

    public static boolean update(NhanVien nv) {
        // BLL validation logic
        return dal.update(nv);
    }

    public static boolean delete(String maNV) {
        // BLL validation logic
        return dal.delete(maNV);
    }
}