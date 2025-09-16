package com.app.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class KetNoiCSDL {
    private static final String URL = "jdbc:mysql://localhost:3306/quan_ly_nha_hang";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getConnection() {
        Connection conn = null;
        try {
            // Tải driver JDBC
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Thiết lập kết nối
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null, "Loi khong tim thay Driver. Vui long kiem tra lai thu vien.", "Loi", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Loi ket noi CSDL: " + e.getMessage(), "Loi", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
        return conn;
    }
}