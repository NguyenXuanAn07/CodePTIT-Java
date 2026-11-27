package ThucHanh3;

import java.util.*;

class DoanhNghiep implements Comparable<DoanhNghiep> {
    private String maDN;
    private String tenDN;
    private int soSinhVien;

    public DoanhNghiep(String maDN, String tenDN, int soSinhVien) {
        this.maDN = maDN;
        this.tenDN = tenDN;
        this.soSinhVien = soSinhVien;
    }

    @Override
    public int compareTo(DoanhNghiep other) {
        if (this.soSinhVien != other.soSinhVien) {
            return Integer.compare(other.soSinhVien, this.soSinhVien);
        }
        return this.maDN.compareTo(other.maDN);
    }

    @Override
    public String toString() {
        return maDN + " " + tenDN + " " + soSinhVien;
    }
}

public class bai3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = Integer.parseInt(sc.nextLine().trim());
        List<DoanhNghiep> danhSach = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String maDN = sc.nextLine().trim();
            String tenDN = sc.nextLine().trim();
            int soSinhVien = Integer.parseInt(sc.nextLine().trim());

            danhSach.add(new DoanhNghiep(maDN, tenDN, soSinhVien));
        }

        Collections.sort(danhSach);

        for (DoanhNghiep dn : danhSach) {
            System.out.println(dn);
        }
    }
}