package com.app.test; //Bạn có thể tạo một package mới tên là 'com.app.test' để chứa các file test

import com.app.util.KetNoiCSDL;
import java.sql.Connection;
import javax.swing.JOptionPane;

public class KiemTraKetNoi {
    public static void main(String[] args) {
        Connection conn = KetNoiCSDL.getConnection();
        if (conn != null) {
            JOptionPane.showMessageDialog(null, "Ket noi CSDL thanh cong!", "Thong bao", JOptionPane.INFORMATION_MESSAGE);
            try {
                conn.close(); // Đóng kết nối sau khi kiểm tra xong
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            JOptionPane.showMessageDialog(null, "Ket noi CSDL that bai.", "Loi", JOptionPane.ERROR_MESSAGE);
        }
    }
}