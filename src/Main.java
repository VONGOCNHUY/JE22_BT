import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BookManager manager = new BookManager();

        int chon;
        do {
            System.out.println("\n===== CHƯƠNG TRÌNH QUẢN LÝ SÁCH =====");
            System.out.println("1. Thêm 1 cuốn sách");
            System.out.println("2. Xóa 1 cuốn sách");
            System.out.println("3. Thay đổi cuốn sách");
            System.out.println("4. Xuất thông tin tất cả sách");
            System.out.println("5. Tìm sách có tiêu đề chứa 'Lập trình'");
            System.out.println("6. Lấy tối đa K sách có giá <= P");
            System.out.println("7. Tìm sách theo danh sách tác giả");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");

            chon = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (chon) {
                case 1 -> {
                    manager.themSach();
                }

                case 2 -> {
                    System.out.print("Nhập mã sách cần xóa: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    manager.xoaSach(id);
                }

                case 3 -> {
                    System.out.print("Nhập mã sách cần sửa: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    manager.suaSach(id);
                }

                case 4 -> {
                    manager.xuatDanhSach();
                }

                case 5 -> {
                    manager.timSachLapTrinh();
                }

                case 6 -> {
                    System.out.print("Nhập K: ");
                    int k = sc.nextInt();
                    System.out.print("Nhập giá P: ");
                    long p = sc.nextLong();
                    manager.laySachTheoGia(k, p);
                    sc.nextLine();

                }

                case 7 -> {
                    manager.timSachTheoTacGia();
                }

                case 0 -> {
                    System.out.println("Thoát chương trình 👋");
                }

                default -> {
                    System.out.println("Chức năng không hợp lệ");
                }
            }

        } while (chon != 0);
    }
}
