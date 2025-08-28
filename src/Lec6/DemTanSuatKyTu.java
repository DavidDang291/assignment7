package Lec6;

import java.util.Scanner;

public class DemTanSuatKyTu {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap chuoi chi chua chu thuong: ");
        String text = scanner.nextLine();

        int[] tanSuat = new int[26];

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c >= 'a' && c <= 'z') {
                tanSuat[c - 'a']++;
            }
        }

        for (int i = 0; i < 26; i++) {
            if (tanSuat[i] > 0) {
                System.out.println((char) (i + 'a') + ": " + tanSuat[i]);
            }
        }
    }
}
