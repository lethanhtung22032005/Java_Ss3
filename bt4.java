public class bt4 {
    public static void sortBooks(int[] arr) {
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i] > arr[j]) {
                    // Đổi chỗ arr[i] và arr[j]
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
    }
    public static void displayBooks(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    public static void main(String[] args) {
        int[] books = {105, 102, 109, 101, 103};
        System.out.print("Trước khi sắp xếp: ");
        displayBooks(books);
        sortBooks(books);
        System.out.print("Sau khi sắp xếp:  ");
        displayBooks(books);
    }
}
