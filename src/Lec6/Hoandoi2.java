
package Lec6;

public class Hoandoi2 {
    public static void swap(int[] mang, int index1, int index2) {
        int temp = mang[index1];
        mang[index1] = mang[index2];
        mang[index2] = temp;
    }

    public static void main(String[] args) {
        int[] mang = {10, 20, 30};
        swap(mang, 0, 2);
        for (int i : mang) {
            System.out.print(i + " ");
        }
    }
}
