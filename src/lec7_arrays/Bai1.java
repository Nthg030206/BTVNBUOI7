/*
 Tìm giá trị lớn nhất và nhỏ nhất (Mảng)
Mô tả: Viết một chương trình cho phép người dùng nhập một danh sách các số nguyên và lưu chúng vào một mảng.
Sau đó, tìm và in ra phần tử có giá trị lớn nhất và giá trị nhỏ nhất trong mảng đó.
Gợi ý: Duyệt qua mảng bằng vòng lặp for. Khởi tạo hai biến max và min với giá trị của phần tử đầu tiên,
sau đó so sánh và cập nhật chúng trong quá trình duyệt.
Ví dụ:
Input: Mảng [12, 49, -2, 26, 5]
Output:
Giá trị lớn nhất là: 49
Giá trị nhỏ nhất là: -2
 */
package lec7_arrays;
import java.util.Scanner;
public class Bai1 {public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
            System.out.print("Nhap n: ");
            int n=sc.nextInt();
            int[] temps = new int[n];
            for(int i=0; i<n; i++){
                System.out.print("Gia tri thu "+(i+1)+": ");
                temps[i] = sc.nextInt();
       }
            int SLN=temps[0];
            for(int i=0; i<n; i++){
                if(temps[i]>SLN){
                    SLN=temps[i];
                }
            }
            System.out.println("So lon nhat la: "+SLN);
            
            int SNN=temps[0];
            for(int i=0; i<n; i++){
                if(temps[i]<SNN){
                    SNN=temps[i];
                }
            }
            System.out.println("So nho nhat la: "+SNN);
            
}
}
