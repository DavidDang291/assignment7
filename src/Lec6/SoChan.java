package Lec6;

import java.util.ArrayList;

public class SoChan {

    public static ArrayList<Integer> laySoChan(int[] mang) {
        ArrayList<Integer> ketQua = new ArrayList<>();
        for (int i = 0; i < mang.length; i++) {
            if (mang[i] % 2 == 0) {
                ketQua.add(mang[i]);
            }
        }
        return ketQua;
    }

    public static void main(String[] args) {
        int[] mangGoc = {1, 2, 3, 4, 5, 6, 7, 8};
        ArrayList<Integer> soChan = laySoChan(mangGoc);
        System.out.println("Cac so chan: " + soChan);
    }
}
