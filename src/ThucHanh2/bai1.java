package ThucHanh2;

import java.util.Scanner;

public class bai1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Đọc số lượng phần tử N
        if (sc.hasNextInt()) {
            int n = sc.nextInt();
            int[] a = new int[n];

            // Đọc dãy số nguyên
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }

            int step = 1;
            // Thực hiện thuật toán sắp xếp nổi bọt
            for (int i = 0; i < n - 1; i++) {
                boolean isSwapped = false;

                // So sánh và hoán đổi các cặp phần tử liền kề
                for (int j = 0; j < n - i - 1; j++) {
                    if (a[j] > a[j + 1]) {
                        int temp = a[j];
                        a[j] = a[j + 1];
                        a[j + 1] = temp;
                        isSwapped = true; // Ghi nhận có sự hoán đổi
                    }
                }

                // Nếu có hoán đổi, in ra trạng thái mảng ở bước hiện tại
                if (isSwapped) {
                    System.out.print("Buoc " + step + ": ");
                    for (int k = 0; k < n; k++) {
                        System.out.print(a[k] + " ");
                    }
                    System.out.println();
                    step++;
                } else {
                    // Mảng đã hoàn toàn được sắp xếp, thoát vòng lặp sớm
                    break;
                }
            }
        }
        sc.close();
    }
}

