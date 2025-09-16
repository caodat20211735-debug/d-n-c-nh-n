-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Máy chủ: 127.0.0.1
-- Thời gian đã tạo: Th9 15, 2025 lúc 06:52 PM
-- Phiên bản máy phục vụ: 10.4.32-MariaDB
-- Phiên bản PHP: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Cơ sở dữ liệu: `quan_ly_nha_hang`
--

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `ban`
--

CREATE TABLE `ban` (
  `MaBan` int(11) NOT NULL,
  `TenBan` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `TrangThai` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `MaNH` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `ban`
--

INSERT INTO `ban` (`MaBan`, `TenBan`, `TrangThai`, `MaNH`) VALUES
(1, 'Bàn 1', 'Trống', 1),
(2, 'Bàn 2', 'Đang sử dụng', 1),
(3, 'Bàn 3', 'Trống', 1),
(4, 'Bàn 4', 'Đã đặt trước', 1),
(5, 'Bàn 5', 'Trống', 1),
(6, 'Bàn 6', 'Trống', 2),
(7, 'Bàn 7', 'Trống', 2);

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `chitiethoadon`
--

CREATE TABLE `chitiethoadon` (
  `MaChiTietHD` int(11) NOT NULL,
  `MaHD` int(11) DEFAULT NULL,
  `MaMon` int(11) DEFAULT NULL,
  `SoLuong` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `chitiethoadon`
--

INSERT INTO `chitiethoadon` (`MaChiTietHD`, `MaHD`, `MaMon`, `SoLuong`) VALUES
(1, 1, 1, 2),
(2, 1, 2, 1),
(3, 2, 2, 3),
(4, 2, 1, 2),
(5, 2, 1, 4),
(6, 2, 2, 3),
(7, 2, 1, 1),
(8, 3, 2, 2),
(9, 4, 1, 1),
(11, 6, 1, 2),
(12, 7, 3, 2),
(13, 6, 1, 2),
(14, 8, 3, 3),
(15, 9, 2, 5),
(16, 10, 1, 44333),
(17, 11, 1, 2),
(18, 11, 3, 1),
(19, 12, 2, 2),
(20, 12, 3, 1),
(21, 13, 3, 1);

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `doanh_thu`
--

CREATE TABLE `doanh_thu` (
  `ma_doanh_thu` int(11) NOT NULL,
  `ma_nha_hang` int(11) NOT NULL,
  `tong_tien` decimal(10,2) NOT NULL,
  `ngay` date NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `hoadon`
--

CREATE TABLE `hoadon` (
  `MaHD` int(11) NOT NULL,
  `MaBan` int(11) DEFAULT NULL,
  `NgayLap` datetime NOT NULL,
  `TongTien` decimal(10,2) DEFAULT NULL,
  `TrangThai` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `hoadon`
--

INSERT INTO `hoadon` (`MaHD`, `MaBan`, `NgayLap`, `TongTien`, `TrangThai`) VALUES
(1, 1, '2025-09-14 12:51:28', 130000.00, 'Đã thanh toán'),
(2, 1, '2025-09-14 13:59:33', 255000.00, 'Đã thanh toán'),
(3, -1, '2025-09-14 14:14:48', NULL, 'Chưa thanh toán'),
(4, 1, '2025-09-14 14:15:26', 45000.00, 'Đã thanh toán'),
(6, 1, '2025-09-14 14:17:53', NULL, 'Đã thanh toán'),
(7, 2, '2025-09-14 14:51:50', NULL, 'Đã thanh toán'),
(8, 1, '2025-09-14 15:21:13', NULL, 'Đã thanh toán'),
(9, 1, '2025-09-14 15:21:38', NULL, 'Đã thanh toán'),
(10, 2, '2025-09-14 15:33:12', NULL, 'Chưa thanh toán'),
(11, 5, '2025-09-14 17:00:00', 160000.00, 'Đã thanh toán'),
(12, 6, '2025-09-14 17:30:00', 115000.00, 'Đã thanh toán'),
(13, 7, '2025-09-14 18:00:00', 75000.00, 'Đã thanh toán');

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `khach_hang`
--

CREATE TABLE `khach_hang` (
  `ma_khach_hang` int(11) NOT NULL,
  `ten_khach_hang` varchar(255) DEFAULT NULL,
  `dia_chi` varchar(255) DEFAULT NULL,
  `so_dien_thoai` varchar(20) DEFAULT NULL,
  `email` varchar(100) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `khach_hang`
--

INSERT INTO `khach_hang` (`ma_khach_hang`, `ten_khach_hang`, `dia_chi`, `so_dien_thoai`, `email`) VALUES
(4, 'abc', 'hà nội', '01484885', 'abc@gmail.com');

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `monan`
--

CREATE TABLE `monan` (
  `MaMon` int(11) NOT NULL,
  `TenMon` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `DonGia` decimal(10,2) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `monan`
--

INSERT INTO `monan` (`MaMon`, `TenMon`, `DonGia`) VALUES
(1, 'Phở Bò', 45000.00),
(2, 'Bún Chả', 40000.00),
(3, 'Gà Quay', 75000.00),
(5, 'bún bò', 50000.00);

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `nhan_vien`
--

CREATE TABLE `nhan_vien` (
  `ma_nhan_vien` int(11) NOT NULL,
  `ten_dang_nhap` varchar(50) NOT NULL,
  `mat_khau` varchar(255) NOT NULL,
  `ho_ten` varchar(100) NOT NULL,
  `ma_nha_hang` int(11) DEFAULT NULL,
  `chuc_vu` varchar(50) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `nhan_vien`
--

INSERT INTO `nhan_vien` (`ma_nhan_vien`, `ten_dang_nhap`, `mat_khau`, `ho_ten`, `ma_nha_hang`, `chuc_vu`) VALUES
(1, 'admin', 'admin', 'Nguoi Quan Tri', NULL, 'Quan ly'),
(8, 'nhanvien', 'nhanvien', 'nhan vien của anh', NULL, 'Nhan vien');

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `nhap_kho`
--

CREATE TABLE `nhap_kho` (
  `ma_phieu_nhap` int(11) NOT NULL,
  `ma_vat_lieu` int(11) NOT NULL,
  `ngay_nhap` date NOT NULL,
  `so_luong_nhap` int(11) NOT NULL,
  `tong_tien` decimal(10,2) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `nhap_kho`
--

INSERT INTO `nhap_kho` (`ma_phieu_nhap`, `ma_vat_lieu`, `ngay_nhap`, `so_luong_nhap`, `tong_tien`) VALUES
(1, 2, '2025-09-13', 55, 88.00),
(2, 2, '2025-09-13', 44, 6789.00);

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `nha_cung_cap`
--

CREATE TABLE `nha_cung_cap` (
  `ma_nha_cung_cap` int(11) NOT NULL,
  `ten_nha_cung_cap` varchar(255) DEFAULT NULL,
  `dia_chi` varchar(255) DEFAULT NULL,
  `so_dien_thoai` varchar(20) DEFAULT NULL,
  `email` varchar(100) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `nha_cung_cap`
--

INSERT INTO `nha_cung_cap` (`ma_nha_cung_cap`, `ten_nha_cung_cap`, `dia_chi`, `so_dien_thoai`, `email`) VALUES
(2, 'xyz', 'thanh hóa', '87575758', 'yxz@gmail.com');

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `nha_hang`
--

CREATE TABLE `nha_hang` (
  `ma_nha_hang` int(11) NOT NULL,
  `ten_nha_hang` varchar(100) NOT NULL,
  `dia_chi_nha_hang` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `nha_hang`
--

INSERT INTO `nha_hang` (`ma_nha_hang`, `ten_nha_hang`, `dia_chi_nha_hang`) VALUES
(1, 'NHÀ HÀNG B', '123 ABC'),
(2, 'NHÀ HÀNG C', '456 XYZ'),
(3, 'AGAG', 'QTQT'),
(4, 'ADAF', 'AGGG');

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `phan_quyen`
--

CREATE TABLE `phan_quyen` (
  `chuc_vu` varchar(50) NOT NULL,
  `mo_ta` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `phan_quyen`
--

INSERT INTO `phan_quyen` (`chuc_vu`, `mo_ta`) VALUES
('Nhan vien', 'Co quyen them don hang'),
('Quan ly', 'Co tat ca cac quyen');

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `quyen_han`
--

CREATE TABLE `quyen_han` (
  `id_quyen` int(11) NOT NULL,
  `chuc_vu` varchar(50) NOT NULL,
  `ten_quyen` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `quyen_han`
--

INSERT INTO `quyen_han` (`id_quyen`, `chuc_vu`, `ten_quyen`) VALUES
(3, 'Nhan vien', 'them_don_hang'),
(2, 'Quan ly', 'quan_ly_kho_hang'),
(1, 'Quan ly', 'quan_ly_nhan_vien');

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `vat_lieu`
--

CREATE TABLE `vat_lieu` (
  `ma_vat_lieu` int(11) NOT NULL,
  `ten_vat_lieu` varchar(100) NOT NULL,
  `don_vi_tinh` varchar(20) NOT NULL,
  `so_luong_ton` int(11) NOT NULL,
  `gia_nhap` decimal(10,2) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `vat_lieu`
--

INSERT INTO `vat_lieu` (`ma_vat_lieu`, `ten_vat_lieu`, `don_vi_tinh`, `so_luong_ton`, `gia_nhap`) VALUES
(2, 'AD', 'VND', 116, 333.00);

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `xuat_kho`
--

CREATE TABLE `xuat_kho` (
  `ma_phieu_xuat` int(11) NOT NULL,
  `ma_vat_lieu` int(11) DEFAULT NULL,
  `ngay_xuat` date DEFAULT NULL,
  `so_luong_xuat` int(11) DEFAULT NULL,
  `tong_tien` decimal(10,2) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Đang đổ dữ liệu cho bảng `xuat_kho`
--

INSERT INTO `xuat_kho` (`ma_phieu_xuat`, `ma_vat_lieu`, `ngay_xuat`, `so_luong_xuat`, `tong_tien`) VALUES
(2, 2, '2025-09-13', 5, 1665.00);

--
-- Chỉ mục cho các bảng đã đổ
--

--
-- Chỉ mục cho bảng `ban`
--
ALTER TABLE `ban`
  ADD PRIMARY KEY (`MaBan`);

--
-- Chỉ mục cho bảng `chitiethoadon`
--
ALTER TABLE `chitiethoadon`
  ADD PRIMARY KEY (`MaChiTietHD`),
  ADD KEY `fk_chitiethoadon_hoadon` (`MaHD`),
  ADD KEY `fk_chitiethoadon_monan` (`MaMon`);

--
-- Chỉ mục cho bảng `doanh_thu`
--
ALTER TABLE `doanh_thu`
  ADD PRIMARY KEY (`ma_doanh_thu`),
  ADD KEY `ma_nha_hang` (`ma_nha_hang`);

--
-- Chỉ mục cho bảng `hoadon`
--
ALTER TABLE `hoadon`
  ADD PRIMARY KEY (`MaHD`);

--
-- Chỉ mục cho bảng `khach_hang`
--
ALTER TABLE `khach_hang`
  ADD PRIMARY KEY (`ma_khach_hang`);

--
-- Chỉ mục cho bảng `monan`
--
ALTER TABLE `monan`
  ADD PRIMARY KEY (`MaMon`);

--
-- Chỉ mục cho bảng `nhan_vien`
--
ALTER TABLE `nhan_vien`
  ADD PRIMARY KEY (`ma_nhan_vien`),
  ADD UNIQUE KEY `ten_dang_nhap` (`ten_dang_nhap`),
  ADD KEY `ma_nha_hang` (`ma_nha_hang`),
  ADD KEY `chuc_vu` (`chuc_vu`);

--
-- Chỉ mục cho bảng `nhap_kho`
--
ALTER TABLE `nhap_kho`
  ADD PRIMARY KEY (`ma_phieu_nhap`),
  ADD KEY `ma_vat_lieu` (`ma_vat_lieu`);

--
-- Chỉ mục cho bảng `nha_cung_cap`
--
ALTER TABLE `nha_cung_cap`
  ADD PRIMARY KEY (`ma_nha_cung_cap`);

--
-- Chỉ mục cho bảng `nha_hang`
--
ALTER TABLE `nha_hang`
  ADD PRIMARY KEY (`ma_nha_hang`),
  ADD UNIQUE KEY `ten_nha_hang` (`ten_nha_hang`);

--
-- Chỉ mục cho bảng `phan_quyen`
--
ALTER TABLE `phan_quyen`
  ADD PRIMARY KEY (`chuc_vu`);

--
-- Chỉ mục cho bảng `quyen_han`
--
ALTER TABLE `quyen_han`
  ADD PRIMARY KEY (`id_quyen`),
  ADD UNIQUE KEY `chuc_vu` (`chuc_vu`,`ten_quyen`);

--
-- Chỉ mục cho bảng `vat_lieu`
--
ALTER TABLE `vat_lieu`
  ADD PRIMARY KEY (`ma_vat_lieu`),
  ADD UNIQUE KEY `ten_vat_lieu` (`ten_vat_lieu`);

--
-- Chỉ mục cho bảng `xuat_kho`
--
ALTER TABLE `xuat_kho`
  ADD PRIMARY KEY (`ma_phieu_xuat`),
  ADD KEY `ma_vat_lieu` (`ma_vat_lieu`);

--
-- AUTO_INCREMENT cho các bảng đã đổ
--

--
-- AUTO_INCREMENT cho bảng `ban`
--
ALTER TABLE `ban`
  MODIFY `MaBan` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- AUTO_INCREMENT cho bảng `chitiethoadon`
--
ALTER TABLE `chitiethoadon`
  MODIFY `MaChiTietHD` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=22;

--
-- AUTO_INCREMENT cho bảng `doanh_thu`
--
ALTER TABLE `doanh_thu`
  MODIFY `ma_doanh_thu` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT cho bảng `hoadon`
--
ALTER TABLE `hoadon`
  MODIFY `MaHD` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=14;

--
-- AUTO_INCREMENT cho bảng `khach_hang`
--
ALTER TABLE `khach_hang`
  MODIFY `ma_khach_hang` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT cho bảng `monan`
--
ALTER TABLE `monan`
  MODIFY `MaMon` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT cho bảng `nhan_vien`
--
ALTER TABLE `nhan_vien`
  MODIFY `ma_nhan_vien` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=9;

--
-- AUTO_INCREMENT cho bảng `nhap_kho`
--
ALTER TABLE `nhap_kho`
  MODIFY `ma_phieu_nhap` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT cho bảng `nha_cung_cap`
--
ALTER TABLE `nha_cung_cap`
  MODIFY `ma_nha_cung_cap` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT cho bảng `nha_hang`
--
ALTER TABLE `nha_hang`
  MODIFY `ma_nha_hang` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT cho bảng `quyen_han`
--
ALTER TABLE `quyen_han`
  MODIFY `id_quyen` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT cho bảng `vat_lieu`
--
ALTER TABLE `vat_lieu`
  MODIFY `ma_vat_lieu` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT cho bảng `xuat_kho`
--
ALTER TABLE `xuat_kho`
  MODIFY `ma_phieu_xuat` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- Các ràng buộc cho các bảng đã đổ
--

--
-- Các ràng buộc cho bảng `chitiethoadon`
--
ALTER TABLE `chitiethoadon`
  ADD CONSTRAINT `fk_chitiethoadon_hoadon` FOREIGN KEY (`MaHD`) REFERENCES `hoadon` (`MaHD`) ON DELETE CASCADE,
  ADD CONSTRAINT `fk_chitiethoadon_monan` FOREIGN KEY (`MaMon`) REFERENCES `monan` (`MaMon`) ON DELETE CASCADE;

--
-- Các ràng buộc cho bảng `doanh_thu`
--
ALTER TABLE `doanh_thu`
  ADD CONSTRAINT `doanh_thu_ibfk_1` FOREIGN KEY (`ma_nha_hang`) REFERENCES `nha_hang` (`ma_nha_hang`) ON DELETE CASCADE;

--
-- Các ràng buộc cho bảng `nhan_vien`
--
ALTER TABLE `nhan_vien`
  ADD CONSTRAINT `nhan_vien_ibfk_1` FOREIGN KEY (`ma_nha_hang`) REFERENCES `nha_hang` (`ma_nha_hang`),
  ADD CONSTRAINT `nhan_vien_ibfk_2` FOREIGN KEY (`chuc_vu`) REFERENCES `phan_quyen` (`chuc_vu`);

--
-- Các ràng buộc cho bảng `nhap_kho`
--
ALTER TABLE `nhap_kho`
  ADD CONSTRAINT `nhap_kho_ibfk_1` FOREIGN KEY (`ma_vat_lieu`) REFERENCES `vat_lieu` (`ma_vat_lieu`);

--
-- Các ràng buộc cho bảng `quyen_han`
--
ALTER TABLE `quyen_han`
  ADD CONSTRAINT `quyen_han_ibfk_1` FOREIGN KEY (`chuc_vu`) REFERENCES `phan_quyen` (`chuc_vu`) ON DELETE CASCADE;

--
-- Các ràng buộc cho bảng `xuat_kho`
--
ALTER TABLE `xuat_kho`
  ADD CONSTRAINT `xuat_kho_ibfk_1` FOREIGN KEY (`ma_vat_lieu`) REFERENCES `vat_lieu` (`ma_vat_lieu`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
