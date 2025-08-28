/*
 Đếm số lần xuất hiện (Mảng)
Mô tả: Viết một chương trình tạo một mảng các số nguyên. Sau đó, 
yêu cầu người dùng nhập vào một số X và đếm xem số X xuất hiện bao nhiêu lần trong mảng đó.
Gợi ý: Sử dụng vòng lặp for để duyệt qua từng phần tử của mảng. 
Dùng một biến đếm (counter) và tăng giá trị của biến này mỗi khi tìm thấy phần tử bằng X.
Ví dụ:
Input: Mảng [2, 5, 6, 5, 2, 5], số cần tìm X = 5
Output: Số 5 xuất hiện 3 lần.
 */
package lec7_arrays;
import java.util.Scanner;
public class Bai3 {public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int X=5;
        int dem=0;
        System.out.print("Nhap n: ");
            int n=sc.nextInt();
            int [] temps= new int[n];
            for(int i=0; i<n; i++){
                System.out.print("Phan tu thu "+(i+1)+": ");
                temps[i] = sc.nextInt();
            }
            for(int i=0; i<n; i++){
                if(X==temps[i]){
                    dem++;
                }
            }
            System.out.println("So "+X+" xuat hien "+dem+" lan");
            
        
        
}
}
