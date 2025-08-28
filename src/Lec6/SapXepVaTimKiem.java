package Lec6;

import java.util.Arrays;
import java.util.Scanner;

public class SapXepVaTimKiem {

    public static void main(String[] args) {
        int[] mang = new int[5];
        Scanner scanner = new Scanner(System.in);

        System.out.println("Nhap 5 so nguyen:");

        for (int i = 0; i < 5; i++) {
            System.out.print("So thu " + (i + 1) + ": ");
            mang[i] = scanner.nextInt();
        }

        Arrays.sort(mang);

        System.out.println("Mang sau khi sap xep tang dan: " + Arrays.toString(mang));

        System.out.print("Nhap so can tim: ");
        int soCanTim = scanner.nextInt();

        int chiSo = -1;
        for (int i = 0; i < mang.length; i++) {
            if (mang[i] == soCanTim) {
                chiSo = i;
                break;
            }
        }

        if (chiSo != -1) {
            System.out.println("So " + soCanTim + " duoc tim thay o vi tri: " + chiSo);
        } else {
            System.out.println("So " + soCanTim + " khong co trong mang.");
        }
    }
}
