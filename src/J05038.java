
import java.util.*;

class NhanVien {
    private String ma, ten, chucVu;
    private long luongNgay, luongThang;
    private int ngayCong;
    private long thuong, phuCap, thucLinh;

    public NhanVien(int stt, String ten, long luongNgay,
                    int ngayCong, String chucVu) {
        this.ma = String.format("NV%02d", stt);
        this.ten = ten;
        this.luongNgay = luongNgay;
        this.ngayCong = ngayCong;
        this.chucVu = chucVu;

        tinhLuong();
    }

    private void tinhLuong() {
        luongThang = luongNgay * ngayCong;

        if (ngayCong >= 25) {
            thuong = luongThang * 20 / 100;
        } else if (ngayCong >= 22) {
            thuong = luongThang * 10 / 100;
        } else {
            thuong = 0;
        }

        switch (chucVu) {
            case "GD":
                phuCap = 250000;
                break;
            case "PGD":
                phuCap = 200000;
                break;
            case "TP":
                phuCap = 180000;
                break;
            case "NV":
                phuCap = 150000;
                break;
        }

        thucLinh = luongThang + thuong + phuCap;
    }

    public long getThucLinh() {
        return thucLinh;
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + luongThang + " "
                + thuong + " " + phuCap + " " + thucLinh;
    }
}

public class J05038 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = Integer.parseInt(sc.nextLine());

        ArrayList<NhanVien> ds = new ArrayList<>();
        long tongChiPhi = 0;

        for (int i = 1; i <= n; i++) {
            String ten = sc.nextLine();
            long luongNgay = Long.parseLong(sc.nextLine());
            int ngayCong = Integer.parseInt(sc.nextLine());
            String chucVu = sc.nextLine();

            NhanVien nv = new NhanVien(
                    i, ten, luongNgay, ngayCong, chucVu
            );

            ds.add(nv);
            tongChiPhi += nv.getThucLinh();
        }

        for (NhanVien nv : ds) {
            System.out.println(nv);
        }

        System.out.println("Tong chi phi tien luong: " + tongChiPhi);
    }
}
