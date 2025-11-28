package Tools;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtils {

    // --- Cấu hình CSDL của bạn ---
    // Sửa lại 3 thông tin này cho khớp với MySQL của bạn
    private static final String DB_URL = "jdbc:mysql://localhost:3306/dulich_db";
    private static final String USER = "root";
    private static final String PASS = "123456"; 
    
    // Tên driver JDBC
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";

   
    public static Connection getConnection() {
        Connection conn = null;
        try {
            // 1. Đăng ký driver JDBC
            Class.forName(DRIVER);
            
            // 2. Tạo kết nối
            conn = DriverManager.getConnection(DB_URL, USER, PASS);
            
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            System.out.println("Không thể kết nối đến CSDL. Chi tiết lỗi: " + e.getMessage());
        }
        return conn;
    }

    /**
     * Phương thức này dùng để đóng kết nối CSDL
     * @param conn Đối tượng Connection cần đóng
     */
    public static void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

  
    public static void main(String[] args) {
        Connection conn = DBUtils.getConnection();
        if (conn != null) {
            System.out.println("Chúc mừng! Kết nối CSDL 'dulich_db' thành công!");
            DBUtils.closeConnection(conn);
        } else {
            System.out.println("Kết nối CSDL thất bại!");
        }
    }
}
