/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lec7_arrays;
import java.util.Scanner;
public class Lec7_Arrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap so ngay: ");
        int n = sc.nextInt();
        int[] temps = new int[n];
        int sum = 0;
        float tb;
        int dem = 0;
        for (int i = 0; i < n; i++) {
            System.out.print("Ngay " + (i + 1) + ": ");
            temps[i] = sc.nextInt();
            sum += temps[i];
        }
        tb = (float)sum / n;
        System.out.printf("Nhiet do trung binh trong " + n + " ngay la: %.1f",tb);
        System.out.println();
        for (int i = 0; i < n; i++) {
            if (temps[i] > tb) {
                dem++;
            }
        }
        System.out.println("Co " + dem + " ngay co nhiet do lon hon trung binh");
    }
}
