package service;

import Model.SinhVien;

import java.util.*;

public class SinhVienService {
    private List<SinhVien> danhSach = new ArrayList<>();

    public SinhVienService() {
        khoiTaoDanhSach();
    }

    // Lấy danh sách sinh viên
    public List<SinhVien> getDanhSach() {
        return danhSach;
    }

    // Sắp xếp theo tên
    public void sapXepTheoTen() {
        danhSach.sort(Comparator.comparing(SinhVien::getHoTen));
    }

    // Tìm sinh viên có điểm cao nhất
    public SinhVien timDiemCaoNhat() {
        if (danhSach.isEmpty()) return null;
        return Collections.max(danhSach, Comparator.comparing(SinhVien::getDiemDauVao));
    }

    // Tính điểm trung bình
    public double tinhDiemTrungBinh() {
        if (danhSach.isEmpty()) return 0;
        return danhSach.stream().mapToDouble(SinhVien::getDiemDauVao).average().orElse(0);
    }

    // Thêm sinh viên mới
    public void themSinhVien(SinhVien sv) {
        danhSach.add(sv);
    }

    // Hiển thị danh sách
    public void hienThiDanhSach() {
        System.out.printf("%-10s %-25s %s\n", "Mã SV", "Họ Tên", "Điểm Đầu Vào");
        System.out.println("-----------------------------------------------");
        for (SinhVien sv : danhSach) {
            System.out.println(sv);
        }
    }

    // Khởi tạo dữ liệu mẫu
    private void khoiTaoDanhSach() {
        danhSach.add(new SinhVien("SV001", "Nguyen Van A", 8.5));
        danhSach.add(new SinhVien("SV002", "Tran Thi B", 9.2));
        danhSach.add(new SinhVien("SV003", "Le Van C", 7.8));
        danhSach.add(new SinhVien("SV004", "Pham Thi D", 8.9));
        danhSach.add(new SinhVien("SV005", "Do Van E", 6.5));
        danhSach.add(new SinhVien("SV006", "Bui Thi F", 9.6));
        danhSach.add(new SinhVien("SV007", "Vo Van G", 8.1));
        danhSach.add(new SinhVien("SV008", "Hoang Thi H", 7.9));
        danhSach.add(new SinhVien("SV009", "Nguyen Van I", 8.0));
        danhSach.add(new SinhVien("SV010", "Tran Van J", 7.3));
        danhSach.add(new SinhVien("SV011", "Pham Thi K", 9.0));
        danhSach.add(new SinhVien("SV012", "Le Van L", 8.7));
        danhSach.add(new SinhVien("SV013", "Do Thi M", 7.6));
        danhSach.add(new SinhVien("SV014", "Nguyen Van N", 9.8));
        danhSach.add(new SinhVien("SV015", "Bui Van O", 6.9));
        danhSach.add(new SinhVien("SV016", "Tran Thi P", 8.3));
        danhSach.add(new SinhVien("SV017", "Vo Van Q", 9.5));
        danhSach.add(new SinhVien("SV018", "Hoang Thi R", 7.2));
        danhSach.add(new SinhVien("SV019", "Pham Van S", 8.8));
        danhSach.add(new SinhVien("SV020", "Le Thi T", 9.1));
    }
}
