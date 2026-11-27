
import java.util.*;

class NhanVien {
    private String ma, ten, chucVu;
    private long luongCoBan, luongThang;
    private int ngayCong;
    private long thuong, phuCap, thuNhap;

    public NhanVien(int stt, String ten, long luongCoBan,
                    int ngayCong, String chucVu) {
        this.ma = String.format("NV%02d", stt);
        this.ten = ten;
        this.luongCoBan = luongCoBan;
        this.ngayCong = ngayCong;
        this.chucVu = chucVu;

        tinhLuong();
    }

    private void tinhLuong() {
        luongThang = luongCoBan * ngayCong;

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

        thuNhap = luongThang + thuong + phuCap;
    }

    public long getThuNhap() {
        return thuNhap;
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + luongThang + " "
                + thuong + " " + phuCap + " " + thuNhap;
    }
}

public class J05041 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = Integer.parseInt(sc.nextLine());

        ArrayList<NhanVien> ds = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            String ten = sc.nextLine();
            long luongCoBan = Long.parseLong(sc.nextLine());
            int ngayCong = Integer.parseInt(sc.nextLine());
            String chucVu = sc.nextLine();

            ds.add(new NhanVien(i, ten, luongCoBan, ngayCong, chucVu));
        }

        // Sap xep thu nhap giam dan
        ds.sort((a, b) -> Long.compare(b.getThuNhap(), a.getThuNhap()));

        for (NhanVien nv : ds) {
            System.out.println(nv);
        }
    }
}
