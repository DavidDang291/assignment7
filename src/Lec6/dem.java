package Lec6;

import java.util.Scanner;
import java.util.ArrayList;

public class dem {

    public static void main(String[] args) {

        ArrayList<Integer> y = new ArrayList<>();
        y.add(2);
        y.add(5);
        y.add(6);
        y.add(5);
        y.add(2);
        y.add(5);

        System.out.println("Mang: " + y);

        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap so X: ");
        int x = scanner.nextInt();

        int count = 0;

        for (int i = 0; i < y.size(); i++) {
            if (y.get(i) == x) {
                count++;
            }
        }

        System.out.println("So " + x + " xuat hien " + count + " lan trong mang.");
    }
}
