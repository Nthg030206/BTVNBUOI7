/*
 Viết một chương trình để quản lý danh sách việc cần làm.
Sử dụng ArrayList<String> để lưu trữ các công việc. Chương trình nên cho phép người dùng:
Thêm một công việc mới.
Xem tất cả các công việc.
Xóa một công việc theo vị trí (chỉ số) của nó.
Gợi ý: Sử dụng các phương thức add(), get(), remove(index), và size() của ArrayList.
Ví dụ:
add("Làm bài tập về nhà")
add("Đi mua sắm")
Xem danh sách -> [Làm bài tập về nhà, Đi mua sắm]
remove(0)
Xem danh sách -> [Đi mua sắm]
 */
package lec7_arrays;
import java.util.ArrayList;
import java.util.Scanner;
public class Bai4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> tasks = new ArrayList<>();
        while (true) {
            System.out.println("1. Them cong viec");
            System.out.println("2. Xem danh sach");
            System.out.println("3. Xoa cong viec theo chi so");
            System.out.println("4. Thoat");
            System.out.print("Chon: ");
            int choice = sc.nextInt();
            sc.nextLine();
            if (choice == 1) {
                System.out.print("Nhap cong viec: ");
                String task = sc.nextLine();
                tasks.add(task);
            } else if (choice == 2) {
                System.out.println(tasks);
            } else if (choice == 3) {
                System.out.print("Nhap chi so can xoa: ");
                int index = sc.nextInt();
                if (index >= 0 && index < tasks.size()) {
                    tasks.remove(index);
                } else {
                    System.out.println("Chi so khong hop le");
                }
            } else if (choice == 4) {
                break;
            }
        }
        sc.close();
    }
}
