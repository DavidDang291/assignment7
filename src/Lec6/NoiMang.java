package Lec6;

public class NoiMang {

    public static int[] noiHaiMang(int[] a1, int[] a2) {
        int[] ketQua = new int[a1.length + a2.length];
        for (int i = 0; i < a1.length; i++) {
            ketQua[i] = a1[i];
        }
        for (int i = 0; i < a2.length; i++) {
            ketQua[a1.length + i] = a2[i];
        }
        return ketQua;
    }

    public static void main(String[] args) {
        int[] mang1 = {1, 2, 3};
        int[] mang2 = {4, 5, 6};
        int[] mangMoi = noiHaiMang(mang1, mang2);

        for (int x : mangMoi) {
            System.out.print(x + " ");
        }
    }
}
