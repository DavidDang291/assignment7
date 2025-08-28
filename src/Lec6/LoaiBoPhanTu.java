package Lec6;

import java.util.ArrayList;

public class LoaiBoPhanTu {

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<Integer>();
        list.add(10);
        list.add(60);
        list.add(25);
        list.add(80);
        list.add(5);
        list.add(95);

        int i = 0;
        for (; i <= list.size(); i++) {
            if (list.get(i) > 50) {
                list.remove(i);
            }
        }

        System.out.println("Danh sach sau khi loai bo: " + list);

    }
}
