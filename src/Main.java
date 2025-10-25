import Model.SinhVien;
import service.SinhVienService;

import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final SinhVienService service = new SinhVienService();

    public static void main(String[] args) {
        int choice;
        do {
            hienThiMenu();
            System.out.print("Chọn chức năng (0 để thoát): ");
            choice = nhapSoNguyen();

            switch (choice) {
                case 1 -> {
                    service.sapXepTheoTen();
                    System.out.println("\n=== DANH SÁCH SAU KHI SẮP XẾP THEO TÊN A → Z ===");
                    service.hienThiDanhSach();
                }
                case 2 -> {
                    SinhVien max = service.timDiemCaoNhat();
                    if (max != null) {
                        System.out.println("\n=== SINH VIÊN CÓ ĐIỂM CAO NHẤT ===");
                        System.out.println(max);
                    } else System.out.println("Danh sách rỗng!");
                }
                case 3 -> {
                    double avg = service.tinhDiemTrungBinh();
                    System.out.printf("\nĐiểm đầu vào trung bình: %.2f\n", avg);
                }
                case 4 -> themSinhVienMoi();
                case 0 -> System.out.println("Đã thoát chương trình!");
                default -> System.out.println("❌ Lựa chọn không hợp lệ!");
            }

            if (choice != 0) {
                System.out.println("\nNhấn Enter để tiếp tục...");
                sc.nextLine();
            }

        } while (choice != 0);
    }

    private static void hienThiMenu() {
        System.out.println("\n========= MENU QUẢN LÝ SINH VIÊN =========");
        System.out.println("1. Sắp xếp danh sách theo tên (A → Z)");
        System.out.println("2. Tìm sinh viên có điểm đầu vào cao nhất");
        System.out.println("3. Tính điểm đầu vào trung bình");
        System.out.println("4. Thêm sinh viên mới từ bàn phím");
        System.out.println("0. Thoát chương trình");
        System.out.println("==========================================");
    }

    private static void themSinhVienMoi() {
        System.out.println("\n=== THÊM SINH VIÊN MỚI ===");
        System.out.print("Nhập mã sinh viên: ");
        String ma = sc.nextLine();
        System.out.print("Nhập họ tên: ");
        String ten = sc.nextLine();
        System.out.print("Nhập điểm đầu vào: ");
        double diem = nhapSoThuc();

        service.themSinhVien(new SinhVien(ma, ten, diem));
        System.out.println("✅ Thêm sinh viên thành công!");
        service.hienThiDanhSach();
    }

    // ----------------- HÀM HỖ TRỢ NHẬP DỮ LIỆU -----------------
    private static int nhapSoNguyen() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Vui lòng nhập số nguyên hợp lệ: ");
            }
        }
    }

    private static double nhapSoThuc() {
        while (true) {
            try {
                return Double.parseDouble(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Vui lòng nhập số hợp lệ: ");
            }
        }
    }
}
