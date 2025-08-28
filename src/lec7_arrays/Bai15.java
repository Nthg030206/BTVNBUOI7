package lec7_arrays;
import java.util.Scanner;
import java.util.ArrayList;

public class Bai15 {
    public static ArrayList<String> arrayToArrayList(String[] arr) {
        ArrayList<String> list = new ArrayList<>();
        for (String s : arr) {
            list.add(s);
        }
        return list;
    }

    public static String[] arrayListToArray(ArrayList<String> list) {
        return list.toArray(new String[0]);
    }

    public static void main(String[] args) {
        String[] arr = {"Ann", "Bob"};
        ArrayList<String> list1 = arrayToArrayList(arr);
        System.out.println("Array to ArrayList: " + list1);

        ArrayList<String> list2 = new ArrayList<>();
        list2.add("Charles");
        list2.add("David");
        String[] newArr = arrayListToArray(list2);
        System.out.print("ArrayList to Array: ");
        for (String s : newArr) {
            System.out.print(s + " ");
        }
    }
}

