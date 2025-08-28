/*
Viết một phương thức nhận vào một ArrayList các số nguyên (có thể chứa phần tử trùng lặp)
và trả về một ArrayList mới không chứa bất kỳ phần tử trùng lặp nào.
Gợi ý: Tạo một ArrayList rỗng để lưu kết quả. Duyệt qua ArrayList ban đầu. Với mỗi phần tử, 
kiểm tra xem nó đã tồn tại trong ArrayList kết quả hay chưa. Nếu chưa có thì thêm vào.
Ví dụ:
Input: [1, 3, 2, 1, 4, 3, 5]
Output: [1, 3, 2, 4, 5]
 */
package lec7_arrays;
import java.util.ArrayList;
public class Bai7 {
    public static ArrayList<Integer> xoaTrungLap(ArrayList<Integer> danhSach) {
        ArrayList<Integer> ketQua = new ArrayList<>();
        for (int so : danhSach) {
            if (!ketQua.contains(so)) {
                ketQua.add(so);
            }
        }
        return ketQua;
    }
    public static void main(String[] args) {
        ArrayList<Integer> ds = new ArrayList<>();
        ds.add(1);
        ds.add(3);
        ds.add(2);
        ds.add(1);
        ds.add(4);
        ds.add(3);
        ds.add(5);
        System.out.println("Danh sach ban dau: " + ds);
        ArrayList<Integer> dsKhongTrungLap = xoaTrungLap(ds);
        System.out.println("Danh sach sau khi khoa trung lap: " + dsKhongTrungLap);
    }
}
