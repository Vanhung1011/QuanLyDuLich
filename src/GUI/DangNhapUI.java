package GUI;

import BLL.TaiKhoanBLL;
import Entities.TaiKhoan;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class DangNhapUI extends JFrame {
    
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	// Biến toàn cục lưu phiên đăng nhập
    public static String username = "";
    
    private JTextField txtUser;
    private JPasswordField txtPass;
    private JButton btnLogin, btnExit;

    public DangNhapUI(String title) {
        setTitle(title);
        setSize(450, 280);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Căn giữa màn hình
        setLayout(new BorderLayout());

        // 1. TIÊU ĐỀ
        JLabel lblTitle = new JLabel("ĐĂNG NHẬP HỆ THỐNG", JLabel.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitle.setForeground(Color.BLUE);
        lblTitle.setBorder(new EmptyBorder(20, 0, 20, 0));
        add(lblTitle, BorderLayout.NORTH);

        // 2. FORM NHẬP LIỆU (Căn chỉnh đẹp)
        JPanel pCenter = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5); // Khoảng cách giữa các ô
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Dòng 1: Tài khoản
        gbc.gridx = 0; gbc.gridy = 0;
        pCenter.add(new JLabel("Tài khoản:"), gbc);
        
        gbc.gridx = 1; gbc.gridy = 0;
        txtUser = new JTextField("admin", 15); // Mặc định admin để test nhanh
        txtUser.setFont(new Font("Arial", Font.PLAIN, 14));
        pCenter.add(txtUser, gbc);

        // Dòng 2: Mật khẩu
        gbc.gridx = 0; gbc.gridy = 1;
        pCenter.add(new JLabel("Mật khẩu:"), gbc);
        
        gbc.gridx = 1; gbc.gridy = 1;
        txtPass = new JPasswordField("123", 15); // Mặc định 123
        txtPass.setFont(new Font("Arial", Font.PLAIN, 14));
        pCenter.add(txtPass, gbc);

        add(pCenter, BorderLayout.CENTER);

        // 3. NÚT BẤM
        JPanel pBot = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));
        
        btnLogin = new JButton("Đăng nhập");
        btnLogin.setBackground(new Color(51, 153, 255));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFont(new Font("Arial", Font.BOLD, 12));
        btnLogin.setPreferredSize(new Dimension(120, 35));
        
        btnExit = new JButton("Thoát");
        btnExit.setBackground(new Color(255, 51, 51));
        btnExit.setForeground(Color.WHITE);
        btnExit.setFont(new Font("Arial", Font.BOLD, 12));
        btnExit.setPreferredSize(new Dimension(100, 35));

        pBot.add(btnLogin);
        pBot.add(btnExit);
        add(pBot, BorderLayout.SOUTH);

        // --- XỬ LÝ SỰ KIỆN ---
        
        // Sự kiện bấm nút
        btnLogin.addActionListener(e -> xuLyDangNhap());
        btnExit.addActionListener(e -> System.exit(0));
        
        // Sự kiện nhấn Enter khi đang nhập mật khẩu
        txtPass.addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) xuLyDangNhap();
            }
        });
    }

    private void xuLyDangNhap() {
        String u = txtUser.getText().trim();
        String p = new String(txtPass.getPassword()).trim();

        if (u.isEmpty() || p.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin!");
            return;
        }

        // Gọi BLL kiểm tra (Chuẩn 3 lớp)
        TaiKhoan tk = TaiKhoanBLL.checkLogin(u, p);

        if (tk != null) {
            username = tk.getMaTK(); // Lưu phiên đăng nhập
            this.dispose(); // Đóng form đăng nhập
            
            // Phân quyền
            if (tk.getVaiTro().equalsIgnoreCase("Admin")) {
                JOptionPane.showMessageDialog(null, "Xin chào Quản trị viên: " + username);
                new AdminUI().setVisible(true);
            } else {
                JOptionPane.showMessageDialog(null, "Xin chào Khách hàng: " + username);
                new UserUI().setVisible(true);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Sai tài khoản hoặc mật khẩu!");
            txtPass.setText("");
            txtPass.requestFocus();
        }
    }

    public void showWindow() {
        this.setVisible(true);
    }
    
    public static void main(String[] args) {
       
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception e) {}
        
        new DangNhapUI("Đăng nhập hệ thống").setVisible(true);
    }
}


