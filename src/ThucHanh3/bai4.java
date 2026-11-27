package ThucHanh3;

import java.util.*;

class MatHang implements Comparable<MatHang> {
    private static int dem = 0;

    private String maMH, tenMH, donVi;
    private long giaMua, giaBan;

    public MatHang(String tenMH, String donVi, long giaMua, long giaBan) {
        this.maMH = String.format("MH%03d", ++dem);
        this.tenMH = tenMH;
        this.donVi = donVi;
        this.giaMua = giaMua;
        this.giaBan = giaBan;
    }

    public long getLoiNhuan() {
        return giaBan - giaMua;
    }

    @Override
    public int compareTo(MatHang other) {
        int cmp = Long.compare(other.getLoiNhuan(), this.getLoiNhuan());
        if (cmp != 0) {
            return cmp;
        }
        return this.maMH.compareTo(other.maMH);
    }

    @Override
    public String toString() {
        return maMH + " " + tenMH + " " + donVi + " "
                + giaMua + " " + giaBan + " " + getLoiNhuan();
    }
}

public class bai4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int m = Integer.parseInt(sc.nextLine().trim());
        List<MatHang> danhSach = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            String tenMH = sc.nextLine().trim();
            String donVi = sc.nextLine().trim();
            long giaMua = Long.parseLong(sc.nextLine().trim());
            long giaBan = Long.parseLong(sc.nextLine().trim());

            danhSach.add(new MatHang(tenMH, donVi, giaMua, giaBan));
        }

        Collections.sort(danhSach);

        for (MatHang mh : danhSach) {
            System.out.println(mh);
        }
    }
}