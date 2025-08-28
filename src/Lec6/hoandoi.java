package Lec6;

import java.util.ArrayList;

public class hoandoi {

    public static void main(String[] args) {
        ArrayList<Integer> y = new ArrayList<>();
        y.add(11);
        y.add(42);
        y.add(-5);
        y.add(27);
        y.add(0);
        y.add(89);
        System.out.println("Mang ban dau: " + y);
        int n = y.size();
        for (int i = 0; i < n / 2; i++) {
            int j = n - 1 - i;
            int temp = y.get(i);
            y.set(i, y.get(j));
            y.set(j, temp);
        }
        System.out.println("Mang sau khi hoan doi: " + y);
    }
}
