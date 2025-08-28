package Lec6;

public class SoLonThuHai {

    public static void main(String[] args) {
        int[] mang = {10, 5, 8, 20, 15, 20};
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int num : mang) {
            if (num > largest) {
                secondLargest = largest;
                largest = num;
            } else if (num > secondLargest && num < largest) {
                secondLargest = num;
            }
        }

        if (secondLargest == Integer.MIN_VALUE) {
            System.out.println("Khong co phan tu lon thu hai.");
        } else {
            System.out.println("Phan tu lon thu hai la: " + secondLargest);
        }
    }
}
