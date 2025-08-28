/*
 Viết một phương thức tên là swap nhận vào một mảng số nguyên và hai chỉ số (index1, index2), sau đó hoán đổi giá trị của hai phần tử tại các vị trí đó.

Gợi ý: Vì mảng được truyền theo tham chiếu, nên mọi thay đổi thực hiện bên trong phương thức sẽ ảnh hưởng trực tiếp đến mảng gốc.

Ví dụ:

Mảng ban đầu: [10, 20, 30]

Gọi: swap(array, 0, 2)

Mảng sau khi gọi hàm: [30, 20, 10]
 */
package lec7_arrays;
import java.util.Scanner;
public class Bai9 {
    public static void swap(int[] arr, int index1, int index2) {
        int temp = arr[index1];
        arr[index1] = arr[index2];
        arr[index2] = temp;
    }
    public static void main(String[] args) {
        int[] array = {10, 20, 30};
        System.out.print("Mang ban dau: ");
        for (int n : array) {
            System.out.print(n + " ");
        }
        System.out.println();

        swap(array, 0, 2);

        System.out.print("Mang sau khi hoan doi: ");
        for (int n : array) {
            System.out.print(n + " ");
        }
    }
}

