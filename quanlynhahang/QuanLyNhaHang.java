/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package quanlynhahang;
import com.app.view.GiaoDienDangNhap;
import java.awt.EventQueue;

/**
 *
 * @author caoda
 */
public class QuanLyNhaHang {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         // Sử dụng EventQueue.invokeLater để đảm bảo giao diện chạy trên luồng xử lý sự kiện riêng
        EventQueue.invokeLater(() -> {
            // Tạo một thể hiện (instance) của form GiaoDienDangNhap
            GiaoDienDangNhap formDangNhap = new GiaoDienDangNhap();
            
            // Hiển thị form
            formDangNhap.setVisible(true);
        });
    
    }
    
}
