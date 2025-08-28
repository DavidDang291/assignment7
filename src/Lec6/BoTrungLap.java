package Lec6;

import java.util.ArrayList;

public class BoTrungLap {

    public static ArrayList<Integer> loaiBoTrungLap(ArrayList<Integer> danhSach) {
        ArrayList<Integer> ketQua = new ArrayList<>();
        for (int i = 0; i < danhSach.size(); i++) {
            int phanTu = danhSach.get(i);
            if (!ketQua.contains(phanTu)) {
                ketQua.add(phanTu);
            }
        }
        return ketQua;
    }

    public static void main(String[] args) {
        ArrayList<Integer> dauVao = new ArrayList<>();
        dauVao.add(1);
        dauVao.add(3);
        dauVao.add(2);
        dauVao.add(1);
        dauVao.add(4);
        dauVao.add(3);
        dauVao.add(5);

        ArrayList<Integer> khongTrungLap = loaiBoTrungLap(dauVao);

        System.out.println("Danh sach ban dau: " + dauVao);
        System.out.println("Danh sach khong trung lap: " + khongTrungLap);
    }
}
