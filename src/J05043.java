
import java.util.*;

class NhanVien {
    private String ma, ten, chucVu;
    private long luongCoBan, luongChinh;
    private int ngayCong;
    private long phuCap, tamUng, conLai;

    public NhanVien(int stt, String ten, String chucVu,
                    long luongCoBan, int ngayCong) {
        this.ma = String.format("NV%02d", stt);
        this.ten = ten;
        this.chucVu = chucVu;
        this.luongCoBan = luongCoBan;
        this.ngayCong = ngayCong;

        tinhLuong();
    }

    private void tinhLuong() {
        switch (chucVu) {
            case "GD":
                phuCap = 500;
                break;
            case "PGD":
                phuCap = 400;
                break;
            case "TP":
                phuCap = 300;
                break;
            case "KT":
                phuCap = 250;
                break;
            default:
                phuCap = 100;
        }

        luongChinh = luongCoBan * ngayCong;

        long tong = luongChinh + phuCap;

        if (tong * 2 / 3 < 25000) {
            tamUng = Math.round(tong * 2.0 / 3 / 1000) * 1000;
        } else {
            tamUng = 25000;
        }

        conLai = tong - tamUng;
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + phuCap + " "
                + luongChinh + " " + tamUng + " " + conLai;
    }
}

public class J05043 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = Integer.parseInt(sc.nextLine());

        ArrayList<NhanVien> ds = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            String ten = sc.nextLine();
            String chucVu = sc.nextLine();
            long luongCoBan = Long.parseLong(sc.nextLine());
            int ngayCong = Integer.parseInt(sc.nextLine());

            ds.add(new NhanVien(i, ten, chucVu,
                    luongCoBan, ngayCong));
        }

        for (NhanVien nv : ds) {
            System.out.println(nv);
        }
    }
}
