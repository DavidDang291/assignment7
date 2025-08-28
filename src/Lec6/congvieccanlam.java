
package Lec6;

import java.util.ArrayList;
import java.util.Scanner;

public class congvieccanlam {
    public static void main(String[] args) {
        ArrayList<String> tasks = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n1. Them cong viec");
            System.out.println("2. Xem cong viec");
            System.out.println("3. Xoa cong viec");
            System.out.println("0. Thoat");
            System.out.print("Nhap lua chon: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                System.out.print("Nhap cong viec: ");
                String task = scanner.nextLine();
                tasks.add(task);
            } else if (choice == 2) {
                for (int i = 0; i < tasks.size(); i++) {
                    System.out.println((i + 1) + ". " + tasks.get(i));
                }
            } else if (choice == 3) {
                System.out.print("Nhap vi tri can xoa: ");
                int index = scanner.nextInt();
                if (index >= 1 && index <= tasks.size()) {
                    tasks.remove(index - 1);
                } else {
                    System.out.println("Vi tri khong hop le.");
                }
            }
        } while (choice != 0);
    }
}

