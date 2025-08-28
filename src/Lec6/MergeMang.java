
package Lec6;

public class MergeMang {
    public static int[] mergeHaiMang(int[] a1, int[] a2) {
        int[] ketQua = new int[a1.length + a2.length];
        int i = 0, j = 0, k = 0;

        while (i < a1.length && j < a2.length) {
            if (a1[i] < a2[j]) {
                ketQua[k++] = a1[i++];
            } else {
                ketQua[k++] = a2[j++];
            }
        }

        while (i < a1.length) {
            ketQua[k++] = a1[i++];
        }

        while (j < a2.length) {
            ketQua[k++] = a2[j++];
        }

        return ketQua;
    }

    public static void main(String[] args) {
        int[] mang1 = {1, 4, 6};
        int[] mang2 = {2, 3, 5};
        int[] mangKetQua = mergeHaiMang(mang1, mang2);

        for (int x : mangKetQua) {
            System.out.print(x + " ");
        }
    }
}

