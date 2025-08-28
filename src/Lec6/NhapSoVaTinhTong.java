package Lec6;

import java.util.ArrayList;
import java.util.Scanner;

public class NhapSoVaTinhTong {

    public static void main(String[] args) {
        ArrayList<Integer> danhSach = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int so;

        System.out.println("Nhap cac so nguyen (nhap -1 de ket thuc):");

        while (true) {
            so = scanner.nextInt();
            if (so == -1) {
                break;
            }
            danhSach.add(so);
        }

        int tong = 0;
        for (int i = 0; i < danhSach.size(); i++) {
            tong += danhSach.get(i);
        }

        System.out.println("Cac so da nhap: " + danhSach);
        System.out.println("Tong la: " + tong);
    }
}
