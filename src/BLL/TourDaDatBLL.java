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
    // 1. HÀM HIỂN THỊ (GUI GỌI ĐỂ ĐỔ BẢNG)
    // =======================================================

    public static TableModel show(String maTK) {
        // Lấy danh sách tour đã đặt của user từ DAL
        ArrayList<TourDaDat> list = dal.getByUser(maTK);
        
        // Cấu hình tên cột cho bảng
        // Cột "ID Đơn" phải ở vị trí 0 để nút Xóa lấy được ID chính xác
        String[] columnNames = {"ID Đơn", "Mã tour", "Tên tour", "Ngày đặt", "Tên khách"};
        
        // Fix lỗi vàng: Định nghĩa rõ kiểu dữ liệu
        Vector<String> cols = new Vector<>();
        for(String s : columnNames) cols.add(s);

        Vector<Vector<Object>> data = new Vector<>();
        for (TourDaDat t : list) {
            Vector<Object> row = new Vector<>();
            row.add(t.getID());          // Cột 0: ID (Quan trọng nhất)
            row.add(t.getMaTour());      // Cột 1: Mã Tour
            row.add(t.getTenTour());     // Cột 2: Tên Tour (DAL đã join bảng để lấy)
            row.add(t.getNgayDat());     // Cột 3: Ngày đặt
            row.add(t.getTenDK());       // Cột 4: Tên người đăng ký
            data.add(row);
        }
        
        // Trả về Model bảng (Không cho phép sửa trực tiếp)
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

    // Đặt Tour (Thêm mới)
    public static boolean insert(TourDaDat t) {
        return dal.insert(t);
    }

    // Hủy Tour (Xóa theo ID)
    public static boolean delete(int id) {
        return dal.delete(id);
    }
    
    // Lấy danh sách gốc (nếu cần xử lý logic khác)
    public static ArrayList<TourDaDat> getByUser(String maTK) {
        return dal.getByUser(maTK);
    }
}