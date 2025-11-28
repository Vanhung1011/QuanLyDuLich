package GUI;

import BLL.TaiKhoanBLL;
import Entities.TaiKhoan;
//import java.awt.event.ActionEvent;
import javax.swing.JOptionPane;

public class ThongTinUserUI extends javax.swing.JFrame {

    // Thêm dòng này để hết báo vàng ở tên Class
    private static final long serialVersionUID = 1L;

    public ThongTinUserUI() {
        initComponents(); 
        this.setLocationRelativeTo(null); // Căn giữa màn hình
        
        // Load thông tin user hiện tại
        show_TaiKhoan();
    }

    // Hiển thị tên đăng nhập hiện tại
    public void show_TaiKhoan(){
        // Lấy username từ biến toàn cục bên DangNhapUI
        txtTenDangNhap.setText(DangNhapUI.username);
        txtTenDangNhap.setEditable(false); // Không cho sửa tên đăng nhập
        txtPassword.setText(""); // Để trống mật khẩu để nhập mới
    }
    
    // --- SỰ KIỆN NÚT LƯU (ĐỔI MẬT KHẨU) ---
    private void btnSuaActionPerformed(java.awt.event.ActionEvent evt) {                                       
        try {
            String user = txtTenDangNhap.getText();
            String pass = new String(txtPassword.getPassword());
            
            if(pass.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Mật khẩu không được để trống!");
                return;
            }

            // Tạo đối tượng tài khoản mới để cập nhật
            TaiKhoan tk = new TaiKhoan();
            tk.setMaTK(user);
            tk.setMatKhau(pass);
            tk.setVaiTro("User"); // Giữ nguyên quyền User

            int confirm = JOptionPane.showConfirmDialog(null, "Bạn chắc chắn muốn đổi mật khẩu?", "Xác nhận", JOptionPane.YES_NO_OPTION);
            
            if (confirm == JOptionPane.YES_OPTION) {
                // Gọi BLL để cập nhật xuống CSDL
                if (TaiKhoanBLL.update(tk)) {
                    JOptionPane.showMessageDialog(null, "Đổi mật khẩu thành công! Vui lòng đăng nhập lại.");
                    this.dispose();
                    new DangNhapUI("Đăng nhập").showWindow();
                } else {
                    JOptionPane.showMessageDialog(null, "Lỗi cập nhật! Vui lòng thử lại.");
                }
            }
        } catch(Exception e) {
            JOptionPane.showMessageDialog(null, "Lỗi: " + e.getMessage());
        }
    }                                      

    // --- SỰ KIỆN NÚT THOÁT ---
    private void btnExitActionPerformed(java.awt.event.ActionEvent evt) {                                        
        this.dispose();
        new UserUI().setVisible(true); // Quay về màn hình chính User
    }                                       

    // --- HIỆN MẬT KHẨU ---
    private void cboxShowPassActionPerformed(java.awt.event.ActionEvent evt) {                                             
        if (cboxShowPass.isSelected()) {
            txtPassword.setEchoChar((char)0); // Hiện
        } else {
            txtPassword.setEchoChar('*');     // Ẩn
        }
    }

    public void showWindow() {
        this.setVisible(true);
    }
    
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ThongTinUserUI().setVisible(true);
            }
        });
    }

    // ==========================================================================
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        btnSua = new javax.swing.JButton();
        btnExit = new javax.swing.JButton();
        txtTenDangNhap = new javax.swing.JTextField();
        txtPassword = new javax.swing.JPasswordField();
        cboxShowPass = new javax.swing.JCheckBox();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel1.setText("ĐỔI MẬT KHẨU");

        jLabel2.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel2.setText("Tên đăng nhập:");

        jLabel3.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel3.setText("Mật khẩu:");

        btnSua.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnSua.setText("Lưu lại");
        btnSua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSuaActionPerformed(evt);
            }
        });

        btnExit.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnExit.setText("Thoát");
        btnExit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExitActionPerformed(evt);
            }
        });

        txtTenDangNhap.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        txtPassword.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        cboxShowPass.setText("Hiện mật khẩu");
        cboxShowPass.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboxShowPassActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(75, 75, 75)
                .addComponent(btnSua, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 112, Short.MAX_VALUE)
                .addComponent(btnExit, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(79, 79, 79))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(34, 34, 34)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cboxShowPass)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(txtTenDangNhap)
                                .addComponent(txtPassword, javax.swing.GroupLayout.DEFAULT_SIZE, 232, Short.MAX_VALUE))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(102, 102, 102)
                        .addComponent(jLabel1)))
                .addContainerGap(52, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(jLabel1)
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtTenDangNhap, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 70, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtPassword, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(cboxShowPass)
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSua)
                    .addComponent(btnExit))
                .addGap(71, 71, 71))
        );

        pack();
    }// </editor-fold>                        

    // Variables declaration - do not modify                     
    private javax.swing.JButton btnExit;
    private javax.swing.JButton btnSua;
    private javax.swing.JCheckBox cboxShowPass;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JTextField txtTenDangNhap;
    // End of variables declaration                   
}