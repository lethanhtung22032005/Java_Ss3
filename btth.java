import java.util.Scanner;

public class btth {

    static final int MAX = 100;
    static int[] ids = new int[MAX];
    static String[] titles = new String[MAX];
    static int[] quantities = new int[MAX];
    static int size = 2;

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Dữ liệu mẫu ban đầu (gộp từ bài 1)
        ids[0] = 1;
        titles[0] = "Lão Hạc";
        quantities[0] = 10;

        ids[1] = 2;
        titles[1] = "Chiếc Lược Ngà";
        quantities[1] = 9;

        int choice;
        do {
            showMenu();
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> showBooks();
                case 2 -> addBook();
                case 3 -> updateQuantity();
                case 4 -> deleteBook();
                case 5 -> searchBook();
                case 6 -> sortByQuantityDesc();
                case 0 -> System.out.println("Thoát chương trình!");
                default -> System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 0);
    }

    static void showMenu() {
        System.out.println("\n=== QUẢN LÝ THƯ VIỆN ===");
        System.out.println("1. Xem danh sách");
        System.out.println("2. Thêm sách mới");
        System.out.println("3. Cập nhật số lượng");
        System.out.println("4. Xóa sách");
        System.out.println("5. Tìm kiếm");
        System.out.println("6. Sắp xếp theo số lượng giảm dần");
        System.out.println("0. Thoát");
        System.out.print("Chọn: ");
    }

    static void showBooks() {
        if (size == 0) {
            System.out.println("Danh sách trống!");
            return;
        }
        System.out.println("Mã | Tên sách | Số lượng");
        for (int i = 0; i < size; i++) {
            System.out.println(ids[i] + " | " + titles[i] + " | " + quantities[i]);
        }
    }

    static void addBook() {
        if (size == MAX) {
            System.out.println("Kho sách đã đầy!");
            return;
        }

        System.out.print("Nhập mã sách: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (findIndexById(id) != -1) {
            System.out.println("Mã sách đã tồn tại!");
            return;
        }

        System.out.print("Nhập tên sách: ");
        String title = sc.nextLine();

        System.out.print("Nhập số lượng: ");
        int qty = sc.nextInt();

        ids[size] = id;
        titles[size] = title;
        quantities[size] = qty;
        size++;

        System.out.println("Thêm sách thành công!");
    }

    static void updateQuantity() {
        System.out.print("Nhập mã sách: ");
        int id = sc.nextInt();

        int index = findIndexById(id);
        if (index == -1) {
            System.out.println("Không tìm thấy sách!");
            return;
        }

        System.out.print("Nhập số lượng mới: ");
        quantities[index] = sc.nextInt();

        System.out.println("Cập nhật thành công!");
    }

    static void deleteBook() {
        System.out.print("Nhập mã sách cần xóa: ");
        int id = sc.nextInt();

        int index = findIndexById(id);
        if (index == -1) {
            System.out.println("Không tìm thấy sách!");
            return;
        }

        for (int i = index; i < size - 1; i++) {
            ids[i] = ids[i + 1];
            titles[i] = titles[i + 1];
            quantities[i] = quantities[i + 1];
        }
        size--;

        System.out.println("Xóa sách thành công!");
    }

    static void searchBook() {
        System.out.print("Nhập từ khóa: ");
        String keyword = sc.nextLine().toLowerCase();

        boolean found = false;
        for (int i = 0; i < size; i++) {
            if (titles[i].toLowerCase().contains(keyword)) {
                System.out.println(ids[i] + " | " + titles[i] + " | " + quantities[i]);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Không có sách phù hợp!");
        }
    }

    static void sortByQuantityDesc() {
        for (int i = 0; i < size - 1; i++) {
            for (int j = i + 1; j < size; j++) {
                if (quantities[i] < quantities[j]) {
                    swap(i, j);
                }
            }
        }
        System.out.println("Đã sắp xếp xong!");
    }

    static void swap(int i, int j) {
        int tempId = ids[i];
        ids[i] = ids[j];
        ids[j] = tempId;

        String tempTitle = titles[i];
        titles[i] = titles[j];
        titles[j] = tempTitle;

        int tempQty = quantities[i];
        quantities[i] = quantities[j];
        quantities[j] = tempQty;
    }

    static int findIndexById(int id) {
        for (int i = 0; i < size; i++) {
            if (ids[i] == id) return i;
        }
        return -1;
    }
}
