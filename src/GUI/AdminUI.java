package GUI;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;


import BLL.*;
import DAL.VeDAL;
import Entities.*;

public class AdminUI extends JFrame {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JTabbedPane tabMain;
    private SimpleBarChart chart;
    
    // Khai báo biến toàn cục
    private JTable tbNV, tbTour, tbXe, tbKS, tbTKUser, tbTKAdmin, tbVe, tbThongKe;
    private DefaultTableModel modelNV, modelTour, modelXe, modelKS, modelTKUser, modelTKAdmin, modelVe, modelThongKe;
    
    private JTextField txtMaNV, txtTenNV, txtSdt, txtDiaChi, txtNgaySinh, txtGioiTinh, txtEmail;
    private JTextField txtMaTour, txtTenTour, txtThoiGian, txtDiaDiem;
    private JComboBox<String> cbXeTour, cbKSTour;
    private JTextField txtMaXe, txtBienSo, txtLoaiXe;
    private JTextField txtMaKS, txtTenKS, txtDiaDiemKS;
    private JTextField txtUserKH, txtUserAdmin;
    private JPasswordField txtPassKH, txtPassAdmin;
    private JTextField txtMaVe, txtThoiGianVe, txtGiaVe;
    private JComboBox<String> cbNguoiDat, cbTourVe, cbNVVe;
    private JTextField txtTongTour, txtTongDoanhThu;

    public AdminUI() {
        setTitle("QUẢN LÝ DU LỊCH - ADMIN");
        setSize(1250, 750);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        initUI();
        
        // Load dữ liệu từ BLL
        loadAllData();
    }
    
    private void initUI() {
        setLayout(new BorderLayout());
        
        // --- HEADER ---
        JPanel pHeader = new JPanel(new BorderLayout());
        pHeader.setBackground(new Color(240, 240, 240));
        pHeader.setBorder(new EmptyBorder(10, 20, 10, 20));

        JLabel lblTitle = new JLabel("QUẢN LÝ DU LỊCH", JLabel.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 26));
        lblTitle.setForeground(Color.BLUE);
        pHeader.add(lblTitle, BorderLayout.CENTER);

        JPanel pUser = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        pUser.setOpaque(false);
        
        JLabel lblIcon = new JLabel("  Admin  ");
        try {
            ImageIcon icon = new ImageIcon("src/Images/employee.jpg");
            Image img = icon.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH);
            lblIcon.setIcon(new ImageIcon(img));
        } catch (Exception e) {}
        lblIcon.setFont(new Font("Arial", Font.BOLD, 14));
        
        JButton btnLogout = new JButton("Đăng xuất");
        btnLogout.setFocusPainted(false);
        btnLogout.addActionListener(e -> {
            if(JOptionPane.showConfirmDialog(this, "Đăng xuất?", "Xác nhận", JOptionPane.YES_NO_OPTION) == 0) {
                dispose();
                new DangNhapUI("Đăng nhập").showWindow();
            }
        });
        
        pUser.add(lblIcon); pUser.add(btnLogout);
        pHeader.add(pUser, BorderLayout.EAST);
        add(pHeader, BorderLayout.NORTH);

        // --- TABS ---
        tabMain = new JTabbedPane();
        tabMain.setFont(new Font("Arial", Font.BOLD, 12));
        tabMain.setBackground(new Color(255, 255, 204));

        tabMain.addTab("Quản lý nhân viên", createTabNhanVien());
        tabMain.addTab("Quản lý tour", createTabTour());
        tabMain.addTab("Quản lý xe", createTabXe());
        tabMain.addTab("Quản lý khách sạn", createTabKhachSan());
        tabMain.addTab("Quản lý tài khoản", createTabTaiKhoan());
        tabMain.addTab("Quản lý vé", createTabVe());
        tabMain.addTab("Thống kê vé", createTabThongKe());
        
        add(tabMain, BorderLayout.CENTER);
    }

    // ================== TAB 1: NHÂN VIÊN ==================
    private JPanel createTabNhanVien() {
        JPanel p = new JPanel(new BorderLayout(10, 10));
        p.setBorder(new EmptyBorder(10, 10, 10, 10));
        JPanel pInput = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 20); gbc.fill = GridBagConstraints.HORIZONTAL; gbc.anchor = GridBagConstraints.WEST;

        txtMaNV = new JTextField(20); txtTenNV = new JTextField(20); txtSdt = new JTextField(20);
        txtDiaChi = new JTextField(20); txtNgaySinh = new JTextField(20); txtGioiTinh = new JTextField(20); txtEmail = new JTextField(20);

        addInputRow(pInput, gbc, 0, "Mã nhân viên", txtMaNV);
        addInputRow(pInput, gbc, 1, "Tên nhân viên", txtTenNV);
        addInputRow(pInput, gbc, 2, "Số điện thoại", txtSdt);
        addInputRow(pInput, gbc, 3, "Địa chỉ", txtDiaChi);
        addInputRow(pInput, gbc, 4, "Ngày sinh", txtNgaySinh);
        addInputRow(pInput, gbc, 5, "Giới tính", txtGioiTinh);
        addInputRow(pInput, gbc, 6, "Email", txtEmail);

        JPanel pBtn = new JPanel(new GridLayout(3, 1, 10, 20));
        pBtn.setBorder(new EmptyBorder(20, 50, 50, 100));

        JButton btnThem = createBtn("Thêm", "IconAdd.jpg");
        btnThem.addActionListener(e -> {
            try {
                NhanVien nv = new NhanVien(txtMaNV.getText(), txtTenNV.getText(), txtSdt.getText(), txtDiaChi.getText(), txtNgaySinh.getText(), txtGioiTinh.getText(), txtEmail.getText());
                // GỌI BLL
                if (NhanVienBLL.insert(nv)) { 
                    JOptionPane.showMessageDialog(this, "Thêm thành công"); loadDataNV();
                } else JOptionPane.showMessageDialog(this, "Thêm thất bại");
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Lỗi: " + ex.getMessage()); }
        });

        JButton btnSua = createBtn("Sửa", "IconUpdate.jpg");
        btnSua.addActionListener(e -> {
            try {
                NhanVien nv = new NhanVien(txtMaNV.getText(), txtTenNV.getText(), txtSdt.getText(), txtDiaChi.getText(), txtNgaySinh.getText(), txtGioiTinh.getText(), txtEmail.getText());
                if (NhanVienBLL.update(nv)) { 
                    JOptionPane.showMessageDialog(this, "Sửa thành công"); loadDataNV();
                } else JOptionPane.showMessageDialog(this, "Sửa thất bại");
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Lỗi: " + ex.getMessage()); }
        });

        JButton btnXoa = createBtn("Xóa", "IconDelete.jpg");
        btnXoa.addActionListener(e -> {
            if (JOptionPane.showConfirmDialog(this, "Xóa NV này?", "Confirm", JOptionPane.YES_NO_OPTION) == 0) {
                if (NhanVienBLL.delete(txtMaNV.getText())) { 
                    JOptionPane.showMessageDialog(this, "Xóa thành công"); loadDataNV();
                }
            }
        });

        pBtn.add(btnThem); pBtn.add(btnSua); pBtn.add(btnXoa);

        JPanel pInputWrap = new JPanel(new FlowLayout(FlowLayout.LEFT)); pInputWrap.add(pInput);
        JPanel pTop = new JPanel(new BorderLayout());
        pTop.add(pInputWrap, BorderLayout.CENTER); pTop.add(pBtn, BorderLayout.EAST);

        tbNV = new JTable();
        styleTable(tbNV);
        
        tbNV.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int r = tbNV.getSelectedRow();
                if (r != -1) {
                    txtMaNV.setText(val(tbNV, r, 0)); txtTenNV.setText(val(tbNV, r, 1));
                    txtSdt.setText(val(tbNV, r, 2)); txtDiaChi.setText(val(tbNV, r, 3));
                    txtNgaySinh.setText(val(tbNV, r, 4)); txtGioiTinh.setText(val(tbNV, r, 5));
                    txtEmail.setText(val(tbNV, r, 6));
                }
            }
        });

        p.add(pTop, BorderLayout.NORTH); p.add(new JScrollPane(tbNV), BorderLayout.CENTER);
        return p;
    }

    // ================== TAB 2: TOUR ==================
    private JPanel createTabTour() {
        JPanel p = new JPanel(new BorderLayout(10, 10)); p.setBorder(new EmptyBorder(10, 10, 10, 10));
        JPanel pInput = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints(); gbc.insets = new Insets(5, 5, 5, 20); gbc.fill = GridBagConstraints.HORIZONTAL;

        txtMaTour = new JTextField(20); txtTenTour = new JTextField(20); txtThoiGian = new JTextField(20); txtDiaDiem = new JTextField(20);
        cbXeTour = new JComboBox<>(); cbKSTour = new JComboBox<>();

        addInputRow(pInput, gbc, 0, "Mã tour", txtMaTour);
        addInputRow(pInput, gbc, 1, "Tên tour", txtTenTour);
        addInputRow(pInput, gbc, 2, "Thời gian", txtThoiGian);
        addInputRow(pInput, gbc, 3, "Địa điểm", txtDiaDiem);
        addInputRow(pInput, gbc, 4, "Mã xe", cbXeTour);
        addInputRow(pInput, gbc, 5, "Mã khách sạn", cbKSTour);

        JPanel pBtn = new JPanel(new GridLayout(3, 1, 10, 20)); pBtn.setBorder(new EmptyBorder(20, 50, 50, 100));
        
        JButton btnThem = createBtn("Thêm", "IconAdd.jpg");
        btnThem.addActionListener(e -> {
            Tour t = new Tour(txtMaTour.getText(), txtTenTour.getText(), txtThoiGian.getText(), txtDiaDiem.getText(), cbXeTour.getSelectedItem().toString(), cbKSTour.getSelectedItem().toString());
            if(TourBLL.insert(t)) { loadDataTour(); }
        });
        JButton btnSua = createBtn("Sửa", "IconUpdate.jpg");
        btnSua.addActionListener(e -> {
            Tour t = new Tour(txtMaTour.getText(), txtTenTour.getText(), txtThoiGian.getText(), txtDiaDiem.getText(), cbXeTour.getSelectedItem().toString(), cbKSTour.getSelectedItem().toString());
            if(TourBLL.update(t)) { loadDataTour(); }
        });
        JButton btnXoa = createBtn("Xóa", "IconDelete.jpg");
        btnXoa.addActionListener(e -> {
            if(TourBLL.delete(txtMaTour.getText())) { loadDataTour(); }
        });

        pBtn.add(btnThem); pBtn.add(btnSua); pBtn.add(btnXoa);

        JPanel pInputWrap = new JPanel(new FlowLayout(FlowLayout.LEFT)); pInputWrap.add(pInput);
        JPanel pTop = new JPanel(new BorderLayout());
        pTop.add(pInputWrap, BorderLayout.CENTER); pTop.add(pBtn, BorderLayout.EAST);

        tbTour = new JTable();
        styleTable(tbTour);
        
        tbTour.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int r = tbTour.getSelectedRow();
                if(r!=-1){
                    txtMaTour.setText(val(tbTour,r,0)); txtTenTour.setText(val(tbTour,r,1));
                    txtThoiGian.setText(val(tbTour,r,2)); txtDiaDiem.setText(val(tbTour,r,3));
                }
            }
        });

        p.add(pTop, BorderLayout.NORTH); p.add(new JScrollPane(tbTour), BorderLayout.CENTER);
        return p;
    }

    // ================== TAB 3: XE ==================
    private JPanel createTabXe() {
        JPanel p = new JPanel(new BorderLayout(10, 10)); p.setBorder(new EmptyBorder(10, 10, 10, 10));
        JPanel pInput = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints(); gbc.insets = new Insets(10, 5, 10, 20); gbc.fill = GridBagConstraints.HORIZONTAL;

        txtMaXe = new JTextField(25); txtBienSo = new JTextField(25); txtLoaiXe = new JTextField(25);

        addInputRow(pInput, gbc, 0, "Mã xe", txtMaXe);
        addInputRow(pInput, gbc, 1, "Biển số", txtBienSo);
        addInputRow(pInput, gbc, 2, "Loại xe", txtLoaiXe);

        JPanel pBtn = new JPanel(new GridLayout(3, 1, 10, 20)); pBtn.setBorder(new EmptyBorder(10, 50, 10, 100));
        
        JButton btnThem = createBtn("Thêm", "IconAdd.jpg");
        btnThem.addActionListener(e -> {
            if(XeBLL.insert(new Xe(txtMaXe.getText(), txtBienSo.getText(), txtLoaiXe.getText()))) loadDataXe();
        });
        JButton btnSua = createBtn("Sửa", "IconUpdate.jpg");
        btnSua.addActionListener(e -> {
            if(XeBLL.update(new Xe(txtMaXe.getText(), txtBienSo.getText(), txtLoaiXe.getText()))) loadDataXe();
        });
        JButton btnXoa = createBtn("Xóa", "IconDelete.jpg");
        btnXoa.addActionListener(e -> {
            if(XeBLL.delete(txtMaXe.getText())) loadDataXe();
        });

        pBtn.add(btnThem); pBtn.add(btnSua); pBtn.add(btnXoa);

        JPanel pInputWrap = new JPanel(new FlowLayout(FlowLayout.LEFT)); pInputWrap.add(pInput);
        JPanel pTop = new JPanel(new BorderLayout());
        pTop.add(pInputWrap, BorderLayout.CENTER); pTop.add(pBtn, BorderLayout.EAST);

        tbXe = new JTable();
        styleTable(tbXe);
        
        tbXe.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int r = tbXe.getSelectedRow();
                if(r!=-1) { txtMaXe.setText(val(tbXe,r,0)); txtBienSo.setText(val(tbXe,r,1)); txtLoaiXe.setText(val(tbXe,r,2)); }
            }
        });

        p.add(pTop, BorderLayout.NORTH); p.add(new JScrollPane(tbXe), BorderLayout.CENTER);
        return p;
    }

    // ================== TAB 4: KHÁCH SẠN ==================
    private JPanel createTabKhachSan() {
        JPanel p = new JPanel(new BorderLayout(10, 10)); p.setBorder(new EmptyBorder(10, 10, 10, 10));
        JPanel pInput = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints(); gbc.insets = new Insets(10, 5, 10, 20); gbc.fill = GridBagConstraints.HORIZONTAL;

        txtMaKS = new JTextField(25); txtTenKS = new JTextField(25); txtDiaDiemKS = new JTextField(25);

        addInputRow(pInput, gbc, 0, "Mã khách sạn", txtMaKS);
        addInputRow(pInput, gbc, 1, "Tên khách sạn", txtTenKS);
        addInputRow(pInput, gbc, 2, "Địa điểm", txtDiaDiemKS);

        JPanel pBtn = new JPanel(new GridLayout(3, 1, 10, 20)); pBtn.setBorder(new EmptyBorder(10, 50, 10, 100));
        
        JButton btnThem = createBtn("Thêm", "IconAdd.jpg");
        btnThem.addActionListener(e -> {
            if(KhachSanBLL.insert(new KhachSan(txtMaKS.getText(), txtTenKS.getText(), txtDiaDiemKS.getText()))) loadDataKS();
        });
        JButton btnSua = createBtn("Sửa", "IconUpdate.jpg");
        btnSua.addActionListener(e -> {
            if(KhachSanBLL.update(new KhachSan(txtMaKS.getText(), txtTenKS.getText(), txtDiaDiemKS.getText()))) loadDataKS();
        });
        JButton btnXoa = createBtn("Xóa", "IconDelete.jpg");
        btnXoa.addActionListener(e -> {
            if(KhachSanBLL.delete(txtMaKS.getText())) loadDataKS();
        });

        pBtn.add(btnThem); pBtn.add(btnSua); pBtn.add(btnXoa);

        JPanel pInputWrap = new JPanel(new FlowLayout(FlowLayout.LEFT)); pInputWrap.add(pInput);
        JPanel pTop = new JPanel(new BorderLayout());
        pTop.add(pInputWrap, BorderLayout.CENTER); pTop.add(pBtn, BorderLayout.EAST);

        tbKS = new JTable();
        styleTable(tbKS);
        
        tbKS.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int r = tbKS.getSelectedRow();
                if(r!=-1) { txtMaKS.setText(val(tbKS,r,0)); txtTenKS.setText(val(tbKS,r,1)); txtDiaDiemKS.setText(val(tbKS,r,2)); }
            }
        });

        p.add(pTop, BorderLayout.NORTH); p.add(new JScrollPane(tbKS), BorderLayout.CENTER);
        return p;
    }

    // ================== TAB 5: TÀI KHOẢN ==================
    private JPanel createTabTaiKhoan() {
        JTabbedPane subTab = new JTabbedPane();
        
        // --- KHÁCH HÀNG ---
        JPanel pKH = new JPanel(new GridLayout(1, 2, 20, 0)); pKH.setBorder(new EmptyBorder(10, 10, 10, 10));
        tbTKUser = new JTable(); styleTable(tbTKUser);
        pKH.add(new JScrollPane(tbTKUser));
        
        JPanel pRightKH = new JPanel(new GridBagLayout());
        GridBagConstraints gbcKH = new GridBagConstraints(); gbcKH.insets = new Insets(10, 5, 10, 5); gbcKH.fill = GridBagConstraints.HORIZONTAL;
        
        JLabel lblTitleRightKH = new JLabel("Tài khoản khách hàng"); lblTitleRightKH.setFont(new Font("Arial", Font.BOLD, 22)); lblTitleRightKH.setForeground(Color.BLUE);
        gbcKH.gridx=0; gbcKH.gridy=0; gbcKH.gridwidth=2; pRightKH.add(lblTitleRightKH, gbcKH);
        gbcKH.gridwidth=1;
        txtUserKH = new JTextField(15); txtPassKH = new JPasswordField(15);
        addInputRow(pRightKH, gbcKH, 1, "Tên đăng nhập:", txtUserKH);
        addInputRow(pRightKH, gbcKH, 2, "Mật khẩu:", txtPassKH);
        
        JPanel pBtnKH = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        JButton btnXoaKH = new JButton("Xóa"); JButton btnThemKH = new JButton("Thêm");
        
        btnThemKH.addActionListener(e -> {
            TaiKhoan tk = new TaiKhoan(txtUserKH.getText(), new String(txtPassKH.getPassword()), "User");
            if(TaiKhoanBLL.insert(tk)) loadDataTK(); 
        });
        btnXoaKH.addActionListener(e -> {
            if(TaiKhoanBLL.delete(txtUserKH.getText())) loadDataTK();
        });
        
        pBtnKH.add(btnXoaKH); pBtnKH.add(btnThemKH);
        gbcKH.gridx=0; gbcKH.gridy=4; gbcKH.gridwidth=2; gbcKH.insets = new Insets(30, 0, 0, 0); pRightKH.add(pBtnKH, gbcKH);
        pKH.add(pRightKH);
        
        // --- QUẢN LÝ ---
        JPanel pAdmin = new JPanel(new GridLayout(1, 2, 20, 0)); pAdmin.setBorder(new EmptyBorder(10, 10, 10, 10));
        tbTKAdmin = new JTable(); styleTable(tbTKAdmin);
        pAdmin.add(new JScrollPane(tbTKAdmin));

        JPanel pRightAdmin = new JPanel(new GridBagLayout());
        GridBagConstraints gbcAdmin = new GridBagConstraints(); gbcAdmin.insets = new Insets(10, 5, 10, 5); gbcAdmin.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblTitleRightAdmin = new JLabel("Tài khoản quản lý"); lblTitleRightAdmin.setFont(new Font("Arial", Font.BOLD, 22)); lblTitleRightAdmin.setForeground(Color.BLUE);
        gbcAdmin.gridx = 0; gbcAdmin.gridy = 0; gbcAdmin.gridwidth = 2; pRightAdmin.add(lblTitleRightAdmin, gbcAdmin);

        gbcAdmin.gridwidth = 1;
        txtUserAdmin = new JTextField(15); txtPassAdmin = new JPasswordField(15);
        addInputRow(pRightAdmin, gbcAdmin, 1, "Tên đăng nhập:", txtUserAdmin);
        addInputRow(pRightAdmin, gbcAdmin, 2, "Mật khẩu:", txtPassAdmin);

        JPanel pBtnAdmin = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        JButton btnThemAdmin = new JButton("Thêm"); JButton btnXoaAdmin = new JButton("Xóa");
        
        btnThemAdmin.addActionListener(e -> {
            TaiKhoan tk = new TaiKhoan(txtUserAdmin.getText(), new String(txtPassAdmin.getPassword()), "Admin");
            if(TaiKhoanBLL.insert(tk)) loadDataTK();
        });
        btnXoaAdmin.addActionListener(e -> {
             if(TaiKhoanBLL.delete(txtUserAdmin.getText())) loadDataTK();
        });
        
        pBtnAdmin.add(btnXoaAdmin); pBtnAdmin.add(btnThemAdmin);
        gbcAdmin.gridx = 0; gbcAdmin.gridy = 4; gbcAdmin.gridwidth = 2; gbcAdmin.insets = new Insets(30, 0, 0, 0); pRightAdmin.add(pBtnAdmin, gbcAdmin);
        pAdmin.add(pRightAdmin);

        subTab.addTab("Khách hàng", pKH); subTab.addTab("Quản lý", pAdmin);
        JPanel wrapper = new JPanel(new BorderLayout()); wrapper.add(subTab, BorderLayout.CENTER);
        return wrapper;
    }

    // ================== TAB 6: VÉ ==================
    private JPanel createTabVe() {
        JPanel p = new JPanel(new BorderLayout(10, 10)); p.setBorder(new EmptyBorder(10, 10, 10, 10));
        JPanel pInput = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints(); gbc.insets = new Insets(5, 5, 5, 20); gbc.fill = GridBagConstraints.HORIZONTAL;

        txtMaVe = new JTextField(20); cbNguoiDat = new JComboBox<>(); cbTourVe = new JComboBox<>(); cbNVVe = new JComboBox<>();
        txtThoiGianVe = new JTextField(20); txtGiaVe = new JTextField(20);

        addInputRow(pInput, gbc, 0, "Mã vé", txtMaVe);
        addInputRow(pInput, gbc, 1, "Người đặt", cbNguoiDat);
        addInputRow(pInput, gbc, 2, "Mã tour", cbTourVe);
        addInputRow(pInput, gbc, 3, "Mã nhân viên", cbNVVe);
        addInputRow(pInput, gbc, 4, "Thời gian", txtThoiGianVe);
        addInputRow(pInput, gbc, 5, "Giá vé", txtGiaVe);

        JPanel pBtn = new JPanel(new GridLayout(3, 1, 10, 20)); pBtn.setBorder(new EmptyBorder(20, 50, 50, 100));
        
        JButton btnThem = createBtn("Thêm", "IconAdd.jpg");
        btnThem.addActionListener(e -> {
            try {
                Ve v = new Ve(
                    txtMaVe.getText(),
                    txtThoiGianVe.getText(),
                    (float) Double.parseDouble(txtGiaVe.getText()),
                    cbTourVe.getSelectedItem().toString(),
                    cbNVVe.getSelectedItem().toString(),
                    cbNguoiDat.getSelectedItem().toString()
                );
                if(VeBLL.insert(v)) loadDataVe();
            } catch(Exception ex) { JOptionPane.showMessageDialog(this, "Lỗi: " + ex.getMessage()); }
        });
        
        JButton btnSua = createBtn("Sửa", "IconUpdate.jpg");
        JButton btnXoa = createBtn("Xóa", "IconDelete.jpg");
        btnXoa.addActionListener(e -> { if(VeBLL.delete(txtMaVe.getText())) loadDataVe(); });

        pBtn.add(btnThem); pBtn.add(btnSua); pBtn.add(btnXoa);

        JPanel pInputWrap = new JPanel(new FlowLayout(FlowLayout.LEFT)); pInputWrap.add(pInput);
        JPanel pTop = new JPanel(new BorderLayout());
        pTop.add(pInputWrap, BorderLayout.CENTER); pTop.add(pBtn, BorderLayout.EAST);

        tbVe = new JTable();
        styleTable(tbVe);
        
        tbVe.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int r = tbVe.getSelectedRow();
                if(r!=-1) {
                    txtMaVe.setText(val(tbVe,r,0)); txtThoiGianVe.setText(val(tbVe,r,4)); txtGiaVe.setText(val(tbVe,r,5));
                }
            }
        });

        p.add(pTop, BorderLayout.NORTH); p.add(new JScrollPane(tbVe), BorderLayout.CENTER);
        return p;
    }

    // ================== TAB 7: THỐNG KÊ ==================
    private JPanel createTabThongKe() {
        JPanel p = new JPanel(new BorderLayout(10, 10)); 
        p.setBorder(new EmptyBorder(10, 10, 10, 10));

        // Chia đôi màn hình: Trên (Biểu đồ) - Dưới (Bảng)
        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT);
        split.setDividerLocation(350);

        // --- 1. BIỂU ĐỒ ---
        chart = new SimpleBarChart(); 
        chart.setBackground(Color.WHITE);
        chart.setBorder(BorderFactory.createTitledBorder("Biểu đồ Doanh thu theo Tour"));
        split.setTopComponent(chart);

        // --- 2. BẢNG DỮ LIỆU ---
        JPanel pBottom = new JPanel(new BorderLayout());
        
        JPanel pTopTable = new JPanel(new BorderLayout());
        JLabel lblTitle = new JLabel("Chi tiết danh sách vé", JLabel.CENTER); 
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20)); lblTitle.setForeground(Color.BLUE);
        pTopTable.add(lblTitle, BorderLayout.CENTER);
        
        JButton btnTaiLai = new JButton("Tải lại");
        btnTaiLai.addActionListener(e -> loadDataThongKe());
        JPanel pBtn = new JPanel(new FlowLayout(FlowLayout.RIGHT)); pBtn.add(btnTaiLai);
        pTopTable.add(pBtn, BorderLayout.EAST);
        pBottom.add(pTopTable, BorderLayout.NORTH);

        String[] cols = {"Mã vé", "Người đặt", "Mã tour", "Mã nhân viên", "Thời gian", "Giá vé"};
        modelThongKe = new DefaultTableModel(cols, 0);
        tbThongKe = new JTable(modelThongKe);
        tbThongKe.setRowHeight(25);
        pBottom.add(new JScrollPane(tbThongKe), BorderLayout.CENTER);

        // Panel Tổng kết
        JPanel pBot = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints(); gbc.insets = new Insets(5, 10, 5, 10); gbc.anchor = GridBagConstraints.EAST;

        txtTongTour = new JTextField("0", 10); txtTongTour.setEditable(false);
        txtTongDoanhThu = new JTextField("0.0", 10); txtTongDoanhThu.setEditable(false);

        gbc.gridx=0; gbc.gridy=0; pBot.add(new JLabel("Tổng số vé:"), gbc);
        gbc.gridx=1; pBot.add(txtTongTour, gbc);
        gbc.gridx=0; gbc.gridy=1; pBot.add(new JLabel("Tổng doanh thu:"), gbc);
        gbc.gridx=1; pBot.add(txtTongDoanhThu, gbc);
        
        JPanel pBotWrapper = new JPanel(new FlowLayout(FlowLayout.RIGHT)); pBotWrapper.add(pBot);
        pBottom.add(pBotWrapper, BorderLayout.SOUTH);
        
        split.setBottomComponent(pBottom);
        p.add(split, BorderLayout.CENTER);
        return p;
    }

    // ================== HELPER METHODS ==================
    private void loadAllData() {
        try {
            loadDataNV(); loadDataTour(); loadDataXe(); loadDataKS(); loadDataTK(); loadDataVe(); loadDataThongKe();
            loadComboboxes();
        } catch (Exception e) {}
    }

    private void loadComboboxes() {
        try {
            cbXeTour.setModel(XeBLL.cbb_show());
            cbKSTour.setModel(KhachSanBLL.cbb_show());
            cbNguoiDat.setModel(TaiKhoanBLL.cbb_show());
            cbTourVe.setModel(TourBLL.cbb_show());
            cbNVVe.setModel(NhanVienBLL.cbb_show());
        } catch (Exception e) {}
    }

    private void loadDataNV() { tbNV.setModel(NhanVienBLL.show()); }
    private void loadDataTour() { tbTour.setModel(TourBLL.show()); }
    private void loadDataXe() { tbXe.setModel(XeBLL.show()); }
    private void loadDataKS() { tbKS.setModel(KhachSanBLL.show()); }
    private void loadDataTK() { tbTKUser.setModel(TaiKhoanBLL.show2()); tbTKAdmin.setModel(TaiKhoanBLL.show1()); }
    private void loadDataVe() { tbVe.setModel(VeBLL.show()); }
    private void loadDataThongKe() {
        try {
            VeDAL dal = new VeDAL();
            ArrayList<Ve> list = dal.getAll(); // Lấy danh sách vé

            // 1. Load Bảng
            modelThongKe.setRowCount(0);
            
            // Map để lưu dữ liệu vẽ biểu đồ (Key: Mã Tour, Value: Tổng tiền)
            Map<String, Double> chartData = new HashMap<>();
            double tongTien = 0;

            for (Ve v : list) {
                modelThongKe.addRow(new Object[]{
                    v.getMaVe(), v.getMaTK(), v.getMaTour(), 
                    v.getMaNV(), v.getThoiGian(), String.format("%,.0f", v.getGiaVe())
                });
                
                // Cộng dồn tiền
                tongTien += v.getGiaVe();
                chartData.merge(v.getMaTour(), (double) v.getGiaVe(), Double::sum);
            }
            
            // 2. Hiển thị Text Tổng
            txtTongTour.setText(String.valueOf(list.size()));
            txtTongDoanhThu.setText(String.format("%,.0f VNĐ", tongTien));
            
            // 3. Vẽ lại biểu đồ
            chart.setData(chartData);
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void addInputRow(JPanel p, GridBagConstraints gbc, int row, String label, Component comp) {
        gbc.gridx = 0; gbc.gridy = row;
        JLabel lbl = new JLabel(label); lbl.setFont(new Font("Arial", Font.BOLD, 12)); p.add(lbl, gbc);
        gbc.gridx = 1; comp.setPreferredSize(new Dimension(250, 25)); p.add(comp, gbc);
    }
    
    private JButton createBtn(String text, String iconName) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setPreferredSize(new Dimension(120, 45));
        btn.setBackground(Color.WHITE);
        return btn;
    }
    
    private void styleTable(JTable table) {
        table.setRowHeight(25); table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
    }
    
    private String val(JTable table, int row, int col) {
        Object o = table.getValueAt(row, col);
        return o == null ? "" : o.toString();
    }
    
    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception e) {}
        SwingUtilities.invokeLater(() -> new AdminUI().setVisible(true));
    }

    // ================== INNER CLASS: BIỂU ĐỒ TỰ VẼ ==================

    class SimpleBarChart extends JPanel {
        private static final long serialVersionUID = 1L;
        private Map<String, Double> data = new HashMap<>();

        public void setData(Map<String, Double> data) {
            this.data = data;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (data == null || data.isEmpty()) {
                g.drawString("Chưa có dữ liệu thống kê", 50, 50);
                return;
            }
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth(); int h = getHeight(); int padding = 50;
            
            double maxVal = 0;
            for(Double v : data.values()) if(v > maxVal) maxVal = v;
            if(maxVal == 0) maxVal = 1;

            g2.setColor(Color.BLACK);
            g2.drawLine(padding, h - padding, w - padding, h - padding);
            g2.drawLine(padding, h - padding, padding, padding);
            g2.drawString("Doanh Thu (VNĐ)", 10, padding - 10);

            int barWidth = (w - 2 * padding) / data.size();
            int i = 0;
            for (Map.Entry<String, Double> entry : data.entrySet()) {
                String key = entry.getKey();
                double val = entry.getValue();
                int barHeight = (int) ((val / maxVal) * (h - 2 * padding));
                int x = padding + i * barWidth + 20;
                int y = h - padding - barHeight;
                
                g2.setColor(new Color(100, 149, 237));
                g2.fillRect(x, y, barWidth - 40, barHeight);
                g2.setColor(Color.BLACK);
                g2.drawRect(x, y, barWidth - 40, barHeight);
                g2.drawString(String.format("%,.0f", val), x, y - 5);
                g2.drawString(key, x, h - padding + 15);
                i++;
            }
        }
    }
}