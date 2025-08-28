package lec7_arrays;
import java.util.Scanner;
public class Bai11 {
    public static void main(String[] args) {
        int[] arr = {10, 5, 8, 20, 15, 20};
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int n : arr) {
            if (n > largest) {
                secondLargest = largest;
                largest = n;
            } else if (n > secondLargest && n < largest) {
                secondLargest = n;
            }
        }

        if (secondLargest == Integer.MIN_VALUE) {
            System.out.println("Khong co phan tu lon thu hai");
        } else {
            System.out.println("Phan tu lon thu hai la: " + secondLargest);
        }
    }
}

