package BLL;

import DAL.VeDAL;
import Entities.Ve;
import java.util.ArrayList;
import java.util.Vector;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;

public class VeBLL {
    
    private static VeDAL dal = new VeDAL();

    // 1. Hiển thị danh sách Vé lên bảng (JTable)
    public static TableModel show(){
        ArrayList<Ve> list = dal.getAll();
        
  
        String[] columnNames = {"Mã vé", "Tên khách", "Mã tour", "Nhân viên", "Thời gian", "Giá vé", "Tài khoản đặt"};
        
        Vector<String> cols = new Vector<>();
        for(String c : columnNames) cols.add(c);
        
        Vector<Vector<Object>> data = new Vector<>();
        for(Ve v : list){
            Vector<Object> row = new Vector<>();
            row.add(v.getMaVe());       
            row.add(v.getMaTK());   
            row.add(v.getMaTour());     
            row.add(v.getMaNV());       
            row.add(v.getThoiGian());   
            row.add(v.getGiaVe());      
            row.add(v.getMaTK());      
            data.add(row);
        }
        
        return new DefaultTableModel(data, cols){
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

    // 2. Logic tính Tổng Số Lượng Vé (Dùng cho Tab Thống kê)
    public static int TongSoLuong() {
        return dal.getAll().size();
    }

    // 3. Logic tính Tổng Doanh Thu 
    public static double TongDoanhThu() {
        double tong = 0;
        ArrayList<Ve> list = dal.getAll();
        for(Ve v : list) {
            tong += v.getGiaVe();
        }
        return tong;
    }
    
    // 4. Các hàm nghiệp vụ Thêm/Sửa/Xóa 
    public static boolean insert(Ve v) {
       
        if (v.getGiaVe() < 0) {
            return false; 
        }
        return dal.insert(v);
    }
    
    public static boolean update(Ve v) {
        if (v.getGiaVe() < 0) {
            return false;
        }
        return dal.update(v);
    }
    
    public static boolean delete(String maVe) {
        return dal.delete(maVe);
    }
}