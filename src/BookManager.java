import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class BookManager {

    private ArrayList<Book> listBook = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    // 1. Thêm 1 cuốn sách
    public void themSach() {
        System.out.print("Nhập mã sách: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Nhập tên sách: ");
        String title = sc.nextLine();

        System.out.print("Nhập tác giả: ");
        String author = sc.nextLine();

        System.out.print("Nhập đơn giá: ");
        long price = sc.nextLong();

        listBook.add(new Book(id, title, author, price));
        System.out.println("✔ Đã thêm sách thành công");
    }

    // 2. Xóa 1 cuốn sách theo mã
    public void xoaSach(int id) {
        boolean found = false;

        for (int i = 0; i < listBook.size(); i++) {
            if (listBook.get(i).getId() == id) {
                listBook.remove(i);
                found = true;
                System.out.println("✔ Đã xóa sách có mã: " + id);
                break;
            }
        }

        if (!found) {
            System.out.println("Không tìm thấy sách có mã: " + id);
        }
    }

    // 3. Thay đổi thông tin sách
    public void suaSach(int id) {
        boolean found = false;
        sc.nextLine();

        for (Book b : listBook) {
            if (b.getId() == id) {

                System.out.print("Nhập tên sách mới: ");
                String title = sc.nextLine();

                System.out.print("Nhập tác giả mới: ");
                String author = sc.nextLine();

                System.out.print("Nhập giá mới: ");
                long price = sc.nextLong();
                sc.nextLine();

                b.setTitle(title);
                b.setAuthor(author);
                b.setPrice(price);

                System.out.println("✔ Đã cập nhật sách có mã: " + id);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Không tìm thấy sách có mã: " + id);
        }
    }


    // 4. Xuất thông tin tất cả sách
    public void xuatDanhSach() {
        if (listBook.isEmpty()) {
            System.out.println("Danh sách rỗng");
            return;
        }
        listBook.forEach(Book::output);
    }

    // 5. Tìm sách có tiêu đề chứa "lập trình" (không phân biệt hoa thường)
    public void timSachLapTrinh() {
        listBook.stream()
                .filter(b -> b.getTitle()
                        .toLowerCase()
                        .contains("lập trình"))
                .forEach(Book::output);
    }

    // 6. Lấy tối đa K sách có giá <= P
    public void laySachTheoGia(int k, long p) {
        listBook.stream()
                .filter(b -> b.getPrice() <= p)
                .limit(k)
                .forEach(Book::output);
    }

    // 7. Tìm sách theo danh sách tác giả
    public void timSachTheoTacGia() {
        Set<String> setTacGia = new HashSet<>();

        System.out.print("Nhập số lượng tác giả cần tìm: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.print("Nhập tên tác giả " + (i + 1) + ": ");
            setTacGia.add(sc.nextLine().toLowerCase());
        }

        listBook.stream()
                .filter(b -> setTacGia.contains(b.getAuthor().toLowerCase()))
                .forEach(Book::output);
    }
}
