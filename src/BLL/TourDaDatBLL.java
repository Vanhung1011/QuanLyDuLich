package BLL;

import DAL.TourDaDatDAL;
import Entities.TourDaDat;
import java.util.ArrayList;
import java.util.Vector;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;

public class TourDaDatBLL {
    
    private static TourDaDatDAL dal = new TourDaDatDAL();

    // =======================================================
    // 1. HÀM HIỂN THỊ
    // =======================================================

    public static TableModel show(String maTK) {
        // Lấy danh sách tour đã đặt của user từ DAL
        ArrayList<TourDaDat> list = dal.getByUser(maTK);
        
 
        String[] columnNames = {"ID Đơn", "Mã tour", "Tên tour", "Ngày đặt", "Tên khách"};
        
        
        Vector<String> cols = new Vector<>();
        for(String s : columnNames) cols.add(s);

        Vector<Vector<Object>> data = new Vector<>();
        for (TourDaDat t : list) {
            Vector<Object> row = new Vector<>();
            row.add(t.getID());          
            row.add(t.getMaTour());      
            row.add(t.getTenTour());     
            row.add(t.getNgayDat());     
            row.add(t.getTenDK());       
            data.add(row);
        }
        
        
        return new DefaultTableModel(data, cols) {
             /**
			 * 
			 */
			private static final long serialVersionUID = 1L;

			@Override
             public boolean isCellEditable(int row, int column) {
                return false;
             }
        };
    }

    // =======================================================
    // 2. HÀM NGHIỆP VỤ (CRUD)
    // =======================================================

    // Đặt Tour 
    public static boolean insert(TourDaDat t) {
        return dal.insert(t);
    }

    // Hủy Tour (Xóa theo ID)
    public static boolean delete(int id) {
        return dal.delete(id);
    }
   
    // Lấy danh sách gốc 
    public static ArrayList<TourDaDat> getByUser(String maTK) {
        return dal.getByUser(maTK);
    }
}