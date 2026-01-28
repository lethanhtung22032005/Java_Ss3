import java.util.Scanner;

public class bt5 {

    // Hàm xóa một mã sách khỏi mảng
    public static int deleteBook(int[] arr, int n, int bookId) {
        int pos = -1;

        // Tìm vị trí bookId
        for (int i = 0; i < n; i++) {
            if (arr[i] == bookId) {
                pos = i;
                break;
            }
        }

        // Nếu không tìm thấy
        if (pos == -1) {
            System.out.println("Không tìm thấy sách mã " + bookId);
            return n;
        }

        // Dồn mảng sang trái để xóa phần tử
        for (int i = pos; i < n - 1; i++) {
            arr[i] = arr[i + 1];
        }

        System.out.println("Đã xóa sách mã " + bookId);
        return n - 1; // giảm số lượng phần tử
    }

    // Hàm in kho sách hiện tại
    public static void displayBooks(int[] arr, int n) {
        System.out.print("Kho sách hiện tại (" + n + " cuốn): [ ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println("]");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Khởi tạo kho sách ban đầu
        int[] books = {101, 102, 103, 104, 105};
        int n = 5; // số lượng sách hiện có

        while (n > 0) {
            // In kho sách hiện tại
            displayBooks(books, n);

            // Nhập mã sách cần xóa
            System.out.print("Nhập mã sách cần xóa (0 để thoát): ");
            int bookId = sc.nextInt();

            if (bookId == 0) {
                break;
            }

            // Gọi hàm xóa
            n = deleteBook(books, n, bookId);
        }

        sc.close();
    }
}
