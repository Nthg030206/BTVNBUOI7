/*
 Nhập Dữ Liệu Không Giới Hạn (ArrayList)
Mô tả: Viết một chương trình cho phép người dùng nhập liên tục các số nguyên và lưu chúng vào một ArrayList. 
Quá trình nhập dữ liệu dừng khi người dùng nhập -1. Sau khi dừng, in ra tất cả các số đã nhập và tổng của chúng.
Gợi ý: Đây là một ví dụ điển hình cho thấy lợi ích của ArrayList so với mảng, vì số lượng phần tử không biết trước.
Sử dụng vòng lặp while để nhập dữ liệu.
Ví dụ:
Input: 10, 20, 5, -1
Output: Các số đã nhập: [10, 20, 5], Tổng là: 35
 */
package lec7_arrays;
import java.util.ArrayList;
import java.util.Scanner;
public class Bai6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> danhSach = new ArrayList<>();
        System.out.println("Nhap cac so nguyen (nhap -1 de dung):");
        while (true) {
            int so = sc.nextInt();
            if (so == -1) {
                break; 
            }
            danhSach.add(so); 
        }
        System.out.println("Cac so da nhap: " + danhSach);
        int tong = 0;
        for (int so : danhSach) {
            tong += so;
        }
        System.out.println("Tong la: " + tong);
        sc.close();
    }
}

