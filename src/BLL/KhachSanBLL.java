package BLL;

import DAL.KhachSanDAL;
import Entities.KhachSan;
import java.util.ArrayList;
import java.util.Vector;
import javax.swing.DefaultComboBoxModel;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;

public class KhachSanBLL {
    // Giữ static để phù hợp với các hàm show() đang là static
    private static KhachSanDAL dal = new KhachSanDAL();

    // --- 1. HÀM HIỂN THỊ DỮ LIỆU BẢNG  ---
    public static TableModel show() {
        ArrayList<KhachSan> list = dal.getAll();
        String[] columnNames = {"Mã KS", "Tên khách sạn", "Địa điểm"};
        Vector<String> cols = new Vector<>();
        for(String s : columnNames) cols.add(s);
        
        Vector<Vector<String>> data = new Vector<>();
        for (KhachSan ks : list) {
            Vector<String> row = new Vector<>();
            row.add(ks.getMaKS());
            row.add(ks.getTenKS());
            row.add(ks.getDiaDiem());
            data.add(row);
        }
        return new DefaultTableModel(data, cols);
    }

    // --- 2. HÀM HIỂN THỊ CHO COMBOBOX ---
    public static DefaultComboBoxModel<String> cbb_show() { // Fix Raw Type warning
        ArrayList<KhachSan> list = dal.getAll();
        Vector<String> items = new Vector<>();
        for (KhachSan ks : list) {
            items.add(ks.getMaKS());
        }
        return new DefaultComboBoxModel<>(items); // Thêm Generics <>
    }

    // --- 3. HÀM LẤY TOÀN BỘ DANH SÁCH  ---
    public static ArrayList<KhachSan> getAll() {
        return dal.getAll();
    }
    
    // --- 4. HÀM CRUD  ---

    public static boolean insert(KhachSan ks) {
        // BLL validation logic (nếu cần)
        return dal.insert(ks);
    }

    public static boolean update(KhachSan ks) {
        // BLL validation logic
        return dal.update(ks);
    }

    public static boolean delete(String maKS) {
        // BLL validation logic
        return dal.delete(maKS);
    }
}