/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.app.view;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import com.app.util.KetNoiCSDL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author caoda
 */
public class GiaoDienNhanVienDuyetBan extends javax.swing.JFrame {
    private DefaultTableModel modelDatBan;
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(GiaoDienNhanVienDuyetBan.class.getName());

    /**
     * Creates new form GiaoDienNhanVienDuyetBan
     */
    public GiaoDienNhanVienDuyetBan() {
        initComponents();
        this.setLocationRelativeTo(null);
        
        // Khởi tạo model cho bảng
        modelDatBan = new DefaultTableModel(new Object[]{"Mã Đặt Bàn", "Mã Bàn", "Tên Khách Hàng", "SĐT", "Trạng Thái"}, 0);
        tblDatBanChoDuyet.setModel(modelDatBan);
        
        loadDanhSachDatBanChoDuyet();
    }
    private void loadDanhSachDatBanChoDuyet() {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = KetNoiCSDL.getConnection();
            String sql = "SELECT * FROM dat_ban WHERE TrangThaiDat = 'ChoDuyet'";
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            
            modelDatBan.setRowCount(0); // Xóa dữ liệu cũ
            while (rs.next()) {
                int maDatBan = rs.getInt("MaDatBan");
                int maBan = rs.getInt("MaBan");
                String tenKH = rs.getString("TenKhachHang");
                String sdt = rs.getString("SoDienThoai");
                String trangThai = rs.getString("TrangThaiDat");
                modelDatBan.addRow(new Object[]{maDatBan, maBan, tenKH, sdt, trangThai});
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Lỗi tải danh sách đặt bàn chờ duyệt: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (conn != null) conn.close();
            } catch (SQLException ex) {}
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tblDatBanChoDuyet = new javax.swing.JTable();
        btnDuyet = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        tblDatBanChoDuyet.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tblDatBanChoDuyet);

        btnDuyet.setText("DUYỆT BÀN ");
        btnDuyet.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDuyetActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 664, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnDuyet)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnDuyet))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnDuyetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDuyetActionPerformed
        // TODO add your handling code here:
        int selectedRow = tblDatBanChoDuyet.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một đơn đặt bàn để duyệt.");
            return;
        }

        int maDatBan = (int) modelDatBan.getValueAt(selectedRow, 0);
        int maBan = (int) modelDatBan.getValueAt(selectedRow, 1);

        Connection conn = null;
        PreparedStatement psDuyetDatBan = null;
        PreparedStatement psCapNhatBan = null;

        try {
            conn = KetNoiCSDL.getConnection();
            conn.setAutoCommit(false);

            // 1. Cập nhật trạng thái đơn đặt bàn thành 'Đã Duyệt'
            String sqlDuyet = "UPDATE dat_ban SET TrangThaiDat = 'DaDuyet' WHERE MaDatBan = ?";
            psDuyetDatBan = conn.prepareStatement(sqlDuyet);
            psDuyetDatBan.setInt(1, maDatBan);
            psDuyetDatBan.executeUpdate();
            
            // 2. Cập nhật trạng thái bàn thành 'DaDat' để không ai khác có thể đặt
            String sqlUpdateBan = "UPDATE ban SET TrangThai = 'DaDat' WHERE MaBan = ?";
            psCapNhatBan = conn.prepareStatement(sqlUpdateBan);
            psCapNhatBan.setInt(1, maBan);
            psCapNhatBan.executeUpdate();

            conn.commit();
            JOptionPane.showMessageDialog(this, "Duyệt đơn đặt bàn thành công!");
            
            // Tải lại bảng để cập nhật giao diện
            loadDanhSachDatBanChoDuyet();
            
        } catch (SQLException e) {
            try {
                if (conn != null) conn.rollback();
            } catch (SQLException ex) {}
            JOptionPane.showMessageDialog(this, "Lỗi khi duyệt đặt bàn: " + e.getMessage());
        } finally {
            try {
                if (psDuyetDatBan != null) psDuyetDatBan.close();
                if (psCapNhatBan != null) psCapNhatBan.close();
                if (conn != null) conn.close();
            } catch (SQLException ex) {}
        }
    }//GEN-LAST:event_btnDuyetActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new GiaoDienNhanVienDuyetBan().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDuyet;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblDatBanChoDuyet;
    // End of variables declaration//GEN-END:variables
}
