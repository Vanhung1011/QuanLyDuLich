package Run;

import GUI.DangNhapUI;
import javax.swing.UIManager;
import javax.swing.SwingUtilities;

public class TestSystem {
    
    public static void main(String[] args) {
        
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // 2. Khởi chạy màn hình Đăng Nhập
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                // Gọi màn hình đăng nhập
                DangNhapUI loginScreen = new DangNhapUI("Hệ thống quản lý du lịch Hoa Sen");
                loginScreen.showWindow();
            }
        });
    }
}