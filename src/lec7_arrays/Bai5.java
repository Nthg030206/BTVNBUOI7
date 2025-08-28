/*
 Viết một phương thức nhận vào một mảng số nguyên và
trả về một ArrayList mới chỉ chứa các số chẵn từ mảng ban đầu.
Gợi ý:
Tạo một ArrayList rỗng.
Duyệt mảng ban đầu, nếu một phần tử là số chẵn (element % 2 == 0), thêm nó vào ArrayList.
Ví dụ:
Input: Mảng [1, 2, 3, 4, 5, 6, 7, 8]
Output: ArrayList chứa [2, 4, 6, 8]
 */
package lec7_arrays;
import java.util.Scanner;
public class Bai5 {public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Nhap n: ");
            int n=sc.nextInt();
            int [] temps= new int[n];
            for(int i=0; i<n; i++){
                System.out.print("Phan tu thu "+(i+1)+": ");
                temps[i] = sc.nextInt();
            }
            System.out.print("Cac so chan trong mang la: ");
            for(int i=0; i<n; i++){
                if(temps[i]%2==0){
                    System.out.print(temps[i]+"  ");
                }
  }   
}
}
