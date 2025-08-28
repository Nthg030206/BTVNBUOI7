/*
Viết một chương trình cho phép người dùng nhập 5 số nguyên vào một mảng.
Sử dụng Arrays.sort() để sắp xếp mảng theo thứ tự tăng dần và in ra mảng đã sắp xếp.
Yêu cầu người dùng nhập một số để tìm và thông báo vị trí (chỉ số) của nó trong mảng đã sắp xếp.
Gợi ý: Sau khi sắp xếp, bạn có thể dùng một vòng lặp đơn giản để tìm chỉ số của phần tử.
Ví dụ:
Input: [40, 20, 50, 10, 30]
Output sau khi sắp xếp: [10, 20, 30, 40, 50]
Số cần tìm: 30 → Output: Số 30 được tìm thấy tại chỉ số 2.
 */
import java.util.Arrays;
import java.util.Scanner;
public class Bai8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[5];
        System.out.println("Nhap 5 so nguyen:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        Arrays.sort(arr);
        System.out.println("Sau khi sap xep: " + Arrays.toString(arr));

        System.out.print("So can tim la: ");
        int target = sc.nextInt();

        int index = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                index = i;
                break;
            }
        }

        if (index != -1) {
            System.out.println("So " + target + " duoc tim thay tai dia chi so " + index);
        } else {
            System.out.println("So " + target + " khong duoc tim thay");
        }

        sc.close();
    }
}
