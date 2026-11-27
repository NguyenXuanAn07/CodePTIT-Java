package ThucHanh3;

import java.util.Scanner;

class GiaoVien {
    private String maNgach;
    private String hoTen;
    private long luongCoBan;
    private int bacLuong;
    private long phuCap;

    public GiaoVien(String maNgach, String hoTen, long luongCoBan) {
        this.maNgach = maNgach;
        this.hoTen = hoTen;
        this.luongCoBan = luongCoBan;
        this.bacLuong = Integer.parseInt(maNgach.substring(2));

        String chucVu = maNgach.substring(0, 2);
        switch (chucVu) {
            case "HT":
                phuCap = 2000000;
                break;
            case "HP":
                phuCap = 900000;
                break;
            default:
                phuCap = 500000;
        }
    }

    public long getThuNhap() {
        return luongCoBan * bacLuong + phuCap;
    }

    @Override
    public String toString() {
        return maNgach + " " + hoTen + " " + bacLuong
                + " " + phuCap + " " + getThuNhap();
    }
}

public class bai2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String maNgach = sc.nextLine().trim();
        String hoTen = sc.nextLine().trim();
        long luongCoBan = sc.nextLong();

        GiaoVien gv = new GiaoVien(maNgach, hoTen, luongCoBan);
        System.out.println(gv);
    }
}