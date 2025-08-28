/*
 Đảo ngược một mảng (Array)
Mô tả: Viết một phương thức nhận vào một mảng các số nguyên
và đảo ngược thứ tự các phần tử trong mảng ngay tại chỗ (không tạo mảng mới).
Gợi ý: Sử dụng vòng lặp for chạy đến một nửa độ dài của mảng (numbers.length / 2). 
Trong mỗi vòng lặp, hoán đổi phần tử tại chỉ số i với phần tử tại chỉ số length - 1 - i.
Ví dụ:
Input: [11, 42, -5, 27, 0, 89]
Output (mảng sau khi đảo ngược): [89, 0, 27, -5, 42, 11]
 */
package lec7_arrays;
import java.util.Scanner;
public class Bai2 {public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
            System.out.print("Nhap n: ");
            int n=sc.nextInt();
            int [] temps= new int[n];
            for(int i=0; i<n; i++){
                System.out.print("Phan tu thu "+(i+1)+": ");
                temps[i] = sc.nextInt();
            }
            System.out.println("Mang sau khi dao nguoc la: ");
            for(int i=n-1; i>=0; i--){
                System.out.print(temps[i]+"   ");
            }
}
}
