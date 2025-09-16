/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.app.view;
import javax.swing.table.DefaultTableModel;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
/**
 *
 * @author caoda
 */
public class GiaoDienThemMon extends javax.swing.JFrame {
    private javax.swing.JTable tblMonAn;
    private javax.swing.JSpinner spnSoLuong;
    private int maBan;
     private javax.swing.JScrollPane jScrollpane1;
     private GiaoDienQuanLyBan parentForm;
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(GiaoDienThemMon.class.getName());

    /**
     * Creates new form GiaoDienThemMon
     */
    public GiaoDienThemMon(int maBan) {
    initComponents();
    this.maBan = maBan;
    this.tblMonAn = tblDanhSachMon; 
    hienThiDanhSachMon();
}
    public GiaoDienThemMon(GiaoDienQuanLyBan parent,int maBan) {
        initComponents();
        this.parentForm = parent;
        this.maBan = maBan;
        // Gán tblMonAn cho tblDanhSachMon đã được khởi tạo
        this.tblMonAn = tblDanhSachMon;
        hienThiDanhSachMon();
        spnSoLuong = new javax.swing.JSpinner();
        
    }
    private void hienThiDanhSachMon() {
    DefaultTableModel model = (DefaultTableModel) this.tblMonAn.getModel();
    model.setRowCount(0);

    Connection conn = null;
    PreparedStatement ps = null;
    ResultSet rs = null;

    try {
        Class.forName("com.mysql.cj.jdbc.Driver");
        conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/quan_ly_nha_hang", "root", "");

        String sql = "SELECT MaMon, TenMon, DonGia FROM MonAn";
        ps = conn.prepareStatement(sql);
        rs = ps.executeQuery();

        while (rs.next()) {
            Object[] row = new Object[]{
                rs.getInt("MaMon"),
                rs.getString("TenMon"),
                rs.getDouble("DonGia")
            };
            model.addRow(row);
        }

    } catch (SQLException | ClassNotFoundException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Lỗi khi tải danh sách món: " + e.getMessage());
    } finally {
        try {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
            if (conn != null) conn.close();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
}
    private void themMonVaoHoaDon(int maBan, int maMon, int soLuong) {
    Connection conn = null;
    PreparedStatement ps = null;
    ResultSet rs = null;

    try {
        Class.forName("com.mysql.cj.jdbc.Driver");
        conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/quan_ly_nha_hang", "root", "");
        conn.setAutoCommit(false);

        int maHD;

        // BƯỚC 1: Tìm kiếm hóa đơn chưa thanh toán của bàn
        String sqlFindHD = "SELECT MaHD FROM HoaDon WHERE MaBan = ? AND TrangThai = 'Chưa thanh toán'";
        ps = conn.prepareStatement(sqlFindHD);
        ps.setInt(1, maBan);
        rs = ps.executeQuery();

        if (rs.next()) {
            // Trường hợp 1: Hóa đơn đã tồn tại, lấy MaHD
            maHD = rs.getInt("MaHD");
        } else {
            // Trường hợp 2: Hóa đơn chưa tồn tại, tạo hóa đơn mới
            String sqlCreateHD = "INSERT INTO HoaDon(MaBan, TrangThai, NgayLap) VALUES (?, 'Chưa thanh toán', NOW())";
            ps = conn.prepareStatement(sqlCreateHD, PreparedStatement.RETURN_GENERATED_KEYS);
            ps.setInt(1, maBan);
            ps.executeUpdate();

            // Lấy MaHD vừa được tạo
            rs = ps.getGeneratedKeys();
            if (rs.next()) {
                maHD = rs.getInt(1);
            } else {
                throw new SQLException("Lỗi khi tạo hóa đơn mới.");
            }

            // Cập nhật trạng thái của bàn thành "Đang sử dụng"
            String sqlUpdateBan = "UPDATE Ban SET TrangThai = 'Đang sử dụng' WHERE MaBan = ?";
            ps = conn.prepareStatement(sqlUpdateBan);
            ps.setInt(1, maBan);
            ps.executeUpdate();
        }

        // BƯỚC 2: Thêm món ăn vào ChiTietHoaDon
        String sqlInsertCTHD = "INSERT INTO ChiTietHoaDon(MaHD, MaMon, SoLuong) VALUES (?, ?, ?)";
        ps = conn.prepareStatement(sqlInsertCTHD);
        ps.setInt(1, maHD);
        ps.setInt(2, maMon);
        ps.setInt(3, soLuong);
        ps.executeUpdate();
        
        conn.commit();
        JOptionPane.showMessageDialog(null, "Đã thêm món vào hóa đơn thành công!");

    } catch (SQLException | ClassNotFoundException e) {
        try {
            if (conn != null) conn.rollback();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "Lỗi khi thêm món: " + e.getMessage());
    } finally {
        try {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
            if (conn != null) conn.close();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
}

    /**+
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tblDanhSachMon = new javax.swing.JTable();
        jTextField1 = new javax.swing.JTextField();
        btnXacNhan = new javax.swing.JButton();
        btnHuy = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        tblDanhSachMon.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tblDanhSachMon);

        btnXacNhan.setText("XÁC NHẬN ");
        btnXacNhan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXacNhanActionPerformed(evt);
            }
        });

        btnHuy.setText("HỦY THÊM ");

        jLabel1.setText("SỐ LƯỢNG MÓN ĂN ");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap(38, Short.MAX_VALUE)
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 184, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(102, 102, 102)
                        .addComponent(btnXacNhan)
                        .addGap(37, 37, 37)
                        .addComponent(btnHuy)))
                .addGap(59, 59, 59))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 263, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnXacNhan)
                    .addComponent(btnHuy))
                .addGap(0, 10, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnXacNhanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXacNhanActionPerformed
        // TODO add your handling code here:
        

                                        
    // Lấy dòng được chọn từ bảng món ăn
    int selectedRow = tblMonAn.getSelectedRow();
    
    // Kiểm tra xem người dùng đã chọn món nào chưa
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Vui lòng chọn một món ăn.", "Lỗi", JOptionPane.ERROR_MESSAGE);
        return;
    }

    // Lấy thông tin món ăn từ dòng đã chọn
    int maMon = (int) tblMonAn.getValueAt(selectedRow, 0);
    String tenMon = (String) tblMonAn.getValueAt(selectedRow, 1);
    double donGia = (double) tblMonAn.getValueAt(selectedRow, 2);
    int soLuong = Integer.parseInt(jTextField1.getText());
    
    // Kiểm tra số lượng
    if (soLuong <= 0) {
        JOptionPane.showMessageDialog(this, "Số lượng phải lớn hơn 0.", "Lỗi", JOptionPane.ERROR_MESSAGE);
        return;
    }
    

    // TODO: Bổ sung code để lưu món ăn vào hóa đơn của bàn đang chọn
    themMonVaoHoaDon(this.maBan, maMon, soLuong);
    if (parentForm != null) {
        // Gọi phương thức cập nhật của form cha để làm mới giao diện
        parentForm.hienThiChiTietHoaDon(maBan, null); 
    }

    // Đóng form thêm món sau khi xác nhận
    this.dispose();
    }//GEN-LAST:event_btnXacNhanActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
         java.awt.EventQueue.invokeLater(new Runnable() {
        public void run() {
            // Thay đổi dòng này:
            // new GiaoDienThemMon().setVisible(true); 
            // thành
            new GiaoDienThemMon(1).setVisible(true); // Truyền một giá trị maBan giả để test
        }
    });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnHuy;
    private javax.swing.JButton btnXacNhan;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTable tblDanhSachMon;
    // End of variables declaration//GEN-END:variables
}
