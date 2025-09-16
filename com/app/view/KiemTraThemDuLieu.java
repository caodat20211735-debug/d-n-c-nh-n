package com.app.view; // Bạn có thể dùng package này nếu đã tạo trước đó

import com.app.util.KetNoiCSDL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class KiemTraThemDuLieu {
    public static void main(String[] args) {
        // Thông tin nhà hàng mẫu để thêm
        String tenNhaHangMoi = "Nha Hang Thu Nghiem";
        String diaChiMoi = "Dia chi test";

        // Câu lệnh SQL để thêm dữ liệu
        String sql = "INSERT INTO nha_hang (ten_nha_hang, dia_chi_nha_hang) VALUES (?, ?)";

        try (Connection conn = KetNoiCSDL.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, tenNhaHangMoi);
            pstmt.setString(2, diaChiMoi);
            
            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected > 0) {
                System.out.println("Them du lieu vao CSDL thanh cong!");
            } else {
                System.out.println("Them du lieu vao CSDL that bai.");
            }
            
        } catch (SQLException e) {
            System.err.println("Loi SQL: " + e.getMessage());
            e.printStackTrace();
        }
    }
}