package ThucHanh3;

import java.util.Scanner;

class NhanVien {
    private static int dem = 0;

    private String maNV, hoTen, chucVu;
    private long luongCoBan;
    private int soNgayCong;

    public NhanVien(String hoTen, long luongCoBan,
                    int soNgayCong, String chucVu) {
        this.maNV = String.format("NV%02d", ++dem);
        this.hoTen = hoTen;
        this.luongCoBan = luongCoBan;
        this.soNgayCong = soNgayCong;
        this.chucVu = chucVu;
    }

    public long getLuongThang() {
        return luongCoBan * soNgayCong;
    }

    public long getThuong() {
        if (soNgayCong >= 25) {
            return getLuongThang() * 20 / 100;
        }
        if (soNgayCong >= 22) {
            return getLuongThang() * 10 / 100;
        }
        return 0;
    }

    public long getPhuCap() {
        switch (chucVu) {
            case "GD":
                return 250000;
            case "PGD":
                return 200000;
            case "TP":
                return 180000;
            default:
                return 150000;
        }
    }

    public long getThuNhap() {
        return getLuongThang() + getThuong() + getPhuCap();
    }

    @Override
    public String toString() {
        return maNV + " " + hoTen + " " + getLuongThang()
                + " " + getThuong() + " " + getPhuCap()
                + " " + getThuNhap();
    }
}

public class bai1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String hoTen = sc.nextLine().trim();
        long luongCoBan = Long.parseLong(sc.nextLine().trim());
        int soNgayCong = Integer.parseInt(sc.nextLine().trim());
        String chucVu = sc.nextLine().trim();

        NhanVien nv = new NhanVien(
                hoTen, luongCoBan, soNgayCong, chucVu
        );

        System.out.println(nv);
    }
}