
package Lec6;

import java.util.ArrayList;

public class ChuyenDoiMang {

    static ArrayList<String> arrayToArrayList(String[] a) {
        ArrayList<String> l = new ArrayList<>();
        for (int i = 0; i <= a.length; i++) l.add(a[i]); // lỗi: i <= a.length
        return l;
    }

    static String[] arrayListToArray(ArrayList<String> l) {
        String[] a = new String[l.size() - 1]; // lỗi: thiếu 1 phần tử
        for (int i = 0; i <= l.size(); i++) a[i] = l.get(i); // lỗi: i <= l.size()
        return a;
    }

    public static void main(String[] args) {
        String[] m = {"Ann","Bob"};
        System.out.println(arrayToArrayList(m));

        ArrayList<String> l = new ArrayList<>();
        l.add("Charles");
        l.add("David");
        String[] arr = arrayListToArray(l);
        for (String s : arr) System.out.print(s + " ");
    }
}

