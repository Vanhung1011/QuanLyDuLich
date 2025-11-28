package BLL;

import DAL.XeDAL;
import Entities.Xe;
import java.util.ArrayList;
import java.util.Vector;
import javax.swing.DefaultComboBoxModel;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;

public class XeBLL {

    private static XeDAL dal = new XeDAL();

    // =======================================================
    // 1. PRESENTATION METHODS 
    // =======================================================
    
    // Hàm hiển thị bảng Xe 
    public static TableModel show() {
        ArrayList<Xe> list = dal.getAll();
        String[] columnNames = {"Mã xe", "Biển số", "Loại xe"};
        Vector<String> cols = new Vector<>();
        for(String s : columnNames) cols.add(s);

        Vector<Vector<String>> data = new Vector<>();
        for (Xe x : list) {
            Vector<String> row = new Vector<>();
            row.add(x.getMaXe());
            row.add(x.getBienSo());
            row.add(x.getLoaiXe());
            data.add(row);
        }
        return new DefaultTableModel(data, cols);
    }

    // Hàm hiển thị cho ComboBox 
    public static DefaultComboBoxModel<String> cbb_show() { 
        ArrayList<Xe> list = dal.getAll();
        Vector<String> items = new Vector<>();
        for (Xe x : list) {
            items.add(x.getMaXe());
        }
        return new DefaultComboBoxModel<>(items); 
    }

    // =======================================================
    // 2. CORE LOGIC METHODS (CRUD & Getter)
    // =======================================================
    
    // Lấy toàn bộ danh sách 
    public static ArrayList<Xe> getAll() {
        return dal.getAll();
    }
    
    // Thêm xe (Create)
    public static boolean insert(Xe x) {
        // BLL validation logic 
        return dal.insert(x);
    }

    // Cập nhật xe (Update)
    public static boolean update(Xe x) {
        // BLL validation logic
        return dal.update(x);
    }

    // Xóa xe (Delete)
    public static boolean delete(String maXe) {
        // BLL logic: kiểm tra ràng buộc (xe còn phục vụ tour không)
        return dal.delete(maXe);
    }
}