/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.app.view;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import java.awt.Dimension;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author caoda
 */
public class GiaoDienQuanLyBan extends javax.swing.JFrame {
    private int maBanDangChon = -1;
    private int maNhaHang;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(GiaoDienQuanLyBan.class.getName());

    /**
     * Creates new form GiaoDienQuanLyBan
     */
    public GiaoDienQuanLyBan(int maNhaHang) {
        initComponents();
        this.maNhaHang = maNhaHang;
        hienThiDanhSachBan();
        
    }
    private void hienThiDanhSachBan() {
    // Xóa các thành phần cũ trên panel để tránh bị lặp
    pnlDanhSachBan.removeAll();

    // Khai báo các biến kết nối và truy vấn
    Connection conn = null;
    PreparedStatement ps = null;
    ResultSet rs = null;

    try {
        // Sửa dòng này trong code của bạn
        String url = "jdbc:mysql://localhost:3306/quan_ly_nha_hang"; // Thay 3306 và tên CSDL nếu cần
        String user = "root"; // Thay bằng username MySQL của bạn
        String password = ""; // Thay bằng password MySQL của bạn
        conn = DriverManager.getConnection(url, user, password);
        // Sửa dòng này trong code của bạn

        // Bước 2: Chuẩn bị câu lệnh SQL
        String sql = "SELECT MaBan, TenBan, TrangThai FROM Ban";
        ps = conn.prepareStatement(sql);
        rs = ps.executeQuery();

        // Bước 3: Duyệt kết quả và tạo nút cho từng bàn
        while (rs.next()) {
            final int maBan = rs.getInt("MaBan");
            final String tenBan = rs.getString("TenBan");
            final String trangThai = rs.getString("TrangThai");

            JButton btnBan = new JButton(tenBan);
            btnBan.setPreferredSize(new Dimension(100, 80));

            // Đổi màu nút dựa trên trạng thái
            if (trangThai.equals("Trống")) {
                btnBan.setBackground(Color.GREEN);
            } else if (trangThai.equals("Đang sử dụng")) {
                btnBan.setBackground(Color.RED);
            } else {
                btnBan.setBackground(Color.ORANGE);
            }

            // Thêm sự kiện click cho nút
            btnBan.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    // Gọi phương thức xử lý khi click vào bàn
                    maBanDangChon = maBan;
                    hienThiChiTietHoaDon(maBan, tenBan);
                }
            });

            pnlDanhSachBan.add(btnBan);
        }
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Lỗi kết nối hoặc truy vấn dữ liệu: " + e.getMessage());
        e.printStackTrace();
    } finally {
        // Đóng các kết nối
        try {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
            if (conn != null) conn.close();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    // Cập nhật lại giao diện
    pnlDanhSachBan.revalidate();
    pnlDanhSachBan.repaint();
}
    // Trong file code của bạn (ví dụ: GiaoDienQuanLyBan.java)
public void hienThiChiTietHoaDon(int maBan, String tenBan) {
    // Xóa dữ liệu cũ trên bảng chi tiết hóa đơn
    DefaultTableModel model = (DefaultTableModel) tblChiTietHoaDon.getModel();
    model.setRowCount(0);

    // Chuẩn bị các biến kết nối
    Connection conn = null;
    PreparedStatement ps = null;
    ResultSet rs = null;

    try {
        // Kết nối CSDL
        Class.forName("com.mysql.cj.jdbc.Driver");
        conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/quan_ly_nha_hang", "root", "");

        // Câu lệnh SQL để lấy chi tiết hóa đơn dựa trên mã bàn
        String sql = "SELECT m.TenMon, cthd.SoLuong, m.DonGia " +
                     "FROM Ban b " +
                     "JOIN HoaDon hd ON b.MaBan = hd.MaBan " +
                     "JOIN ChiTietHoaDon cthd ON hd.MaHD = cthd.MaHD " +
                     "JOIN MonAn m ON cthd.MaMon = m.MaMon " +
                     "WHERE b.MaBan = ? AND hd.TrangThai = 'Chưa thanh toán'";
        
        ps = conn.prepareStatement(sql);
        ps.setInt(1, maBan);
        rs = ps.executeQuery();
        
        double tongTien = 0;
        
        while (rs.next()) {
            String tenMon = rs.getString("TenMon");
            int soLuong = rs.getInt("SoLuong");
            double donGia = rs.getDouble("DonGia");
            double thanhTien = soLuong * donGia;
            tongTien += thanhTien;
            
            // Thêm dữ liệu vào bảng chi tiết hóa đơn
            Object[] row = new Object[]{tenMon, soLuong, donGia, thanhTien};
            model.addRow(row);
        }
        
        // Hiển thị tổng tiền
        lblTongTien.setText(String.valueOf(tongTien));

    } catch (SQLException | ClassNotFoundException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Lỗi khi lấy chi tiết hóa đơn: " + e.getMessage());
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
private void thanhToanHoaDon() {
    // Sử dụng biến toàn cục maBanDangChon
    if (maBanDangChon == -1) {
        JOptionPane.showMessageDialog(this, "Vui lòng chọn một bàn để thanh toán.", "Thông báo", JOptionPane.WARNING_MESSAGE);
        return;
    }

    Connection conn = null;
    PreparedStatement psHoaDon = null;
    PreparedStatement psBan = null;

    try {
        Class.forName("com.mysql.cj.jdbc.Driver");
        conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/quan_ly_nha_hang", "root", "");
        conn.setAutoCommit(false); // Bắt đầu giao dịch (Transaction)

        // Cập nhật trạng thái của Hóa đơn thành 'Đã thanh toán'
        String sqlHoaDon = "UPDATE HoaDon SET TrangThai = 'Đã thanh toán' WHERE MaBan = ? AND TrangThai = 'Chưa thanh toán'";
        psHoaDon = conn.prepareStatement(sqlHoaDon);
        psHoaDon.setInt(1, maBanDangChon);
        psHoaDon.executeUpdate();

        // Cập nhật trạng thái của Bàn thành 'Trống'
        String sqlBan = "UPDATE Ban SET TrangThai = 'Trống' WHERE MaBan = ?";
        psBan = conn.prepareStatement(sqlBan);
        psBan.setInt(1, maBanDangChon);
        psBan.executeUpdate();

        conn.commit(); // Hoàn tất giao dịch

        JOptionPane.showMessageDialog(this, "Thanh toán thành công!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
        
        // Làm mới giao diện để cập nhật trạng thái bàn và xóa bảng chi tiết
        hienThiDanhSachBan();
        
        DefaultTableModel model = (DefaultTableModel) tblChiTietHoaDon.getModel();
        model.setRowCount(0); // Xóa dữ liệu trên bảng chi tiết
        lblTongTien.setText("0");
        
        // Reset lại biến mã bàn đang chọn sau khi thanh toán
        maBanDangChon = -1;

    } catch (SQLException | ClassNotFoundException e) {
        try {
            if (conn != null) {
                conn.rollback(); // Hoàn tác giao dịch nếu có lỗi
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Lỗi khi thanh toán: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
    } finally {
        try {
            if (psHoaDon != null) psHoaDon.close();
            if (psBan != null) psBan.close();
            if (conn != null) conn.close();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
}
private void huyHoaDon(int maBan) {
    Connection conn = null;
    PreparedStatement ps = null;
    ResultSet rs = null;

    try {
        conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/quan_ly_nha_hang", "root", "");
        conn.setAutoCommit(false); // Bắt đầu transaction

        // B1: Lấy mã hóa đơn chưa thanh toán của bàn
        String sqlFindHD = "SELECT MaHD FROM HoaDon WHERE MaBan = ? AND TrangThai = 'Chưa thanh toán'";
        ps = conn.prepareStatement(sqlFindHD);
        ps.setInt(1, maBan);
        rs = ps.executeQuery();
        
        int maHD = -1;
        if (rs.next()) {
            maHD = rs.getInt("MaHD");
        }
        rs.close();
        ps.close();

        if (maHD != -1) {
            // B2: Xóa các món trong chi tiết hóa đơn
            String sqlDeleteCTHD = "DELETE FROM ChiTietHoaDon WHERE MaHD = ?";
            ps = conn.prepareStatement(sqlDeleteCTHD);
            ps.setInt(1, maHD);
            ps.executeUpdate();
            ps.close();

            // B3: Xóa hóa đơn
            String sqlDeleteHD = "DELETE FROM HoaDon WHERE MaHD = ?";
            ps = conn.prepareStatement(sqlDeleteHD);
            ps.setInt(1, maHD);
            ps.executeUpdate();
            ps.close();

            // B4: Cập nhật trạng thái bàn thành 'Trống'
            String sqlUpdateBan = "UPDATE Ban SET TrangThai = 'Trống' WHERE MaBan = ?";
            ps = conn.prepareStatement(sqlUpdateBan);
            ps.setInt(1, maBan);
            ps.executeUpdate();
            
            conn.commit(); // Hoàn tất transaction
            JOptionPane.showMessageDialog(this, "Đã hủy hóa đơn thành công!");
        } else {
            JOptionPane.showMessageDialog(this, "Bàn này không có hóa đơn nào để hủy.");
        }

    } catch (SQLException e) {
        try {
            if (conn != null) conn.rollback(); // Rollback nếu có lỗi
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Lỗi khi hủy hóa đơn: " + e.getMessage());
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


    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlDanhSachBan = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblChiTietHoaDon = new javax.swing.JTable();
        pnlChucNang = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        lblTongTien = new javax.swing.JTextField();
        btnThemMon = new javax.swing.JButton();
        btnThanhToan = new javax.swing.JButton();
        btnHuyHoaDon = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jTextField3 = new javax.swing.JTextField();
        btnQuanLyMon = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        tblChiTietHoaDon.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "MÃ MÓN", "TÊN MÓN", "SỐ LƯỢNG ", "ĐƠN GIÁ", "THÀNH TIỀN "
            }
        ));
        jScrollPane1.setViewportView(tblChiTietHoaDon);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 417, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 59, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 1, Short.MAX_VALUE))
        );

        jLabel1.setText("TỔNG TIỀN ");

        btnThemMon.setText(" THÊM MÓN ");
        btnThemMon.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThemMonActionPerformed(evt);
            }
        });

        btnThanhToan.setText("THANH TOÁN ");
        btnThanhToan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThanhToanActionPerformed(evt);
            }
        });

        btnHuyHoaDon.setText("HỦY HÓA ĐƠN ");
        btnHuyHoaDon.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHuyHoaDonActionPerformed(evt);
            }
        });

        jLabel2.setText("TÊN KHÁCH HÀNG ");

        jLabel3.setText("ĐIA CHỈ ");

        jLabel4.setText("SỐ ĐIỆN THOẠI ");

        btnQuanLyMon.setText("QUẢN LÝ MÓN ");
        btnQuanLyMon.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnQuanLyMonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlChucNangLayout = new javax.swing.GroupLayout(pnlChucNang);
        pnlChucNang.setLayout(pnlChucNangLayout);
        pnlChucNangLayout.setHorizontalGroup(
            pnlChucNangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlChucNangLayout.createSequentialGroup()
                .addGroup(pnlChucNangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlChucNangLayout.createSequentialGroup()
                        .addGap(60, 60, 60)
                        .addGroup(pnlChucNangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(pnlChucNangLayout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addGap(59, 59, 59)
                                .addComponent(lblTongTien, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(pnlChucNangLayout.createSequentialGroup()
                                .addGroup(pnlChucNangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel3))
                                .addGap(18, 18, 18)
                                .addGroup(pnlChucNangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jTextField1)
                                    .addComponent(jTextField2)))
                            .addGroup(pnlChucNangLayout.createSequentialGroup()
                                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jTextField3))))
                    .addGroup(pnlChucNangLayout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(btnThemMon)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnThanhToan)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnHuyHoaDon))
                    .addGroup(pnlChucNangLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(btnQuanLyMon)))
                .addContainerGap(40, Short.MAX_VALUE))
        );
        pnlChucNangLayout.setVerticalGroup(
            pnlChucNangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlChucNangLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(pnlChucNangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel1)
                    .addComponent(lblTongTien, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlChucNangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlChucNangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3)
                    .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlChucNangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4)
                    .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnlChucNangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnThemMon)
                    .addComponent(btnThanhToan)
                    .addComponent(btnHuyHoaDon))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 91, Short.MAX_VALUE)
                .addComponent(btnQuanLyMon))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlDanhSachBan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlChucNang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(62, 62, 62))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlDanhSachBan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(pnlChucNang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(30, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnThemMonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemMonActionPerformed
        if (maBanDangChon != -1) {
        // Pass 'this' (the current form) and the table ID
        GiaoDienThemMon themMonForm = new GiaoDienThemMon(this, maBanDangChon);
        themMonForm.setVisible(true);
    } else {
        JOptionPane.showMessageDialog(this, "Vui lòng chọn một bàn để thêm món.", "Thông báo", JOptionPane.WARNING_MESSAGE);
    } 
    }//GEN-LAST:event_btnThemMonActionPerformed

    private void btnThanhToanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThanhToanActionPerformed
        // TODO add your handling code here:
        thanhToanHoaDon();
    }//GEN-LAST:event_btnThanhToanActionPerformed

    private void btnHuyHoaDonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHuyHoaDonActionPerformed
        // TODO add your handling code here:
        if (maBanDangChon != -1) {
        int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc chắn muốn hủy hóa đơn này?", "Xác nhận hủy", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            huyHoaDon(maBanDangChon);
            // Sau khi hủy thành công, cập nhật lại giao diện
            hienThiDanhSachBan();
            hienThiChiTietHoaDon(-1, ""); // Hoặc bất kỳ giá trị nào để xóa dữ liệu trên bảng
        }
    } else {
        JOptionPane.showMessageDialog(this, "Vui lòng chọn một bàn để hủy hóa đơn.");
    }
    }//GEN-LAST:event_btnHuyHoaDonActionPerformed

    private void btnQuanLyMonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuanLyMonActionPerformed
        // TODO add your handling code here:
        // Tạo một đối tượng của form GiaoDienQuanLyMon
    GiaoDienQuanLyMon quanLyMonForm = new GiaoDienQuanLyMon();
    
    // Hiển thị form đó
    quanLyMonForm.setVisible(true);
    }//GEN-LAST:event_btnQuanLyMonActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new GiaoDienQuanLyBan(1).setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnHuyHoaDon;
    private javax.swing.JButton btnQuanLyMon;
    private javax.swing.JButton btnThanhToan;
    private javax.swing.JButton btnThemMon;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField lblTongTien;
    private javax.swing.JPanel pnlChucNang;
    private javax.swing.JPanel pnlDanhSachBan;
    private javax.swing.JTable tblChiTietHoaDon;
    // End of variables declaration//GEN-END:variables
}
