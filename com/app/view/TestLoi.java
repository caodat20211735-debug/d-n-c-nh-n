package com.app.test;

import com.app.view.GiaoDienKhachHang;
import com.app.view.GiaoDienThanhToan;
import javax.swing.table.DefaultTableModel;
import java.util.Vector;

public class TestLoi {

    public static void main(String[] args) {
        // Bước 1: Kiểm tra constructor GiaoDienThanhToan
        System.out.println("Kiểm tra constructor GiaoDienThanhToan...");
        try {
            // TẠO DỮ LIỆU GIẢ LẬP ĐỂ KIỂM TRA
            int maBanTest = 5; // Thay đổi giá trị này để kiểm tra
            
            // Tạo một model giỏ hàng giả lập với dữ liệu hợp lệ
            DefaultTableModel modelTest = new DefaultTableModel(
                new Object[]{"Mã Món", "Tên Món", "Đơn Giá", "Số Lượng"}, 0
            );
            
            // Thêm một vài món ăn giả lập vào giỏ hàng
            modelTest.addRow(new Object[]{1, "Phở Bò", 45000.0, 2});
            modelTest.addRow(new Object[]{2, "Bún Riêu", 40000.0, 1});
            
            // KHỞI TẠO GIAO DIỆN THANH TOÁN
            GiaoDienThanhToan testFrame = new GiaoDienThanhToan(maBanTest, modelTest);
            testFrame.setVisible(true);
            
            System.out.println("TEST PASSED: GiaoDienThanhToan khởi tạo thành công với Mã Bàn = " + maBanTest);

        } catch (Exception e) {
            System.err.println("TEST FAILED: GiaoDienThanhToan bị lỗi.");
            e.printStackTrace();
        }

    }
}