package BLL;

import DAL.TourDAL;
import Entities.Tour;
import java.util.ArrayList;
import java.util.Vector;
import javax.swing.DefaultComboBoxModel;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;

public class TourBLL {
    
    private static TourDAL dal = new TourDAL();

    // --- 1. HÀM HIỂN THỊ DỮ LIỆU BẢNG ---
    public static TableModel show() {
        ArrayList<Tour> list = dal.getAll();
        String[] columnNames = {"Mã tour", "Tên tour", "Thời gian", "Địa điểm", "Mã xe", "Mã KS"};
        Vector<String> cols = new Vector<>();
        for(String s : columnNames) cols.add(s);

        Vector<Vector<String>> data = new Vector<>();
        for (Tour t : list) {
            Vector<String> row = new Vector<>();
            row.add(t.getMaTour());
            row.add(t.getTenTour());
            row.add(t.getThoiGian());
            row.add(t.getDiaDiem());
            row.add(t.getMaXe());
            row.add(t.getMaKS());
            data.add(row);
        }
        return new DefaultTableModel(data, cols);
    }

    // --- 2. HÀM HIỂN THỊ CHO COMBOBOX 
    public static DefaultComboBoxModel<String> cbb_show() { 
        ArrayList<Tour> list = dal.getAll();
        Vector<String> items = new Vector<>();
        for (Tour t : list) {
            items.add(t.getMaTour());
        }
        return new DefaultComboBoxModel<>(items); 
    }

    // --- 3. HÀM LẤY TOÀN BỘ DANH SÁCH  ---
    public static ArrayList<Tour> getAll() {
        return dal.getAll();
    }
    
    // --- 4. HÀM LẤY TOUR THEO ID  ---
    public static Tour getById(String maTour) {
        return dal.getById(maTour);
    }
    
    // --- 5. HÀM CRUD  ---

    public static boolean insert(Tour t) {
        
        return dal.insert(t);
    }

    public static boolean update(Tour t) {

        return dal.update(t);
    }

    public static boolean delete(String maTour) {
        
        return dal.delete(maTour);
    }
}