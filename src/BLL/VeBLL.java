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
        
        // Tên cột hiển thị trên bảng
        // Thứ tự này QUAN TRỌNG để khớp với việc lấy dữ liệu ở AdminUI
        String[] columnNames = {"Mã vé", "Tên khách", "Mã tour", "Nhân viên", "Thời gian", "Giá vé", "Tài khoản đặt"};
        
        Vector<String> cols = new Vector<>();
        for(String c : columnNames) cols.add(c);
        
        Vector<Vector<Object>> data = new Vector<>();
        for(Ve v : list){
            Vector<Object> row = new Vector<>();
            row.add(v.getMaVe());       // Cột 0
            row.add(v.getMaTK());   // Cột 1
            row.add(v.getMaTour());     // Cột 2
            row.add(v.getMaNV());       // Cột 3
            row.add(v.getThoiGian());   // Cột 4
            row.add(v.getGiaVe());      // Cột 5 (Double)
            row.add(v.getMaTK());       // Cột 6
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

    // 3. Logic tính Tổng Doanh Thu (Dùng cho Tab Thống kê)
    public static double TongDoanhThu() {
        double tong = 0;
        ArrayList<Ve> list = dal.getAll();
        for(Ve v : list) {
            tong += v.getGiaVe();
        }
        return tong;
    }
    
    // 4. Các hàm nghiệp vụ Thêm/Sửa/Xóa (GUI sẽ gọi hàm này thay vì gọi trực tiếp DAL)
    public static boolean insert(Ve v) {
        // Logic kiểm tra dữ liệu trước khi thêm
        if (v.getGiaVe() < 0) {
            return false; // Giá vé không được âm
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