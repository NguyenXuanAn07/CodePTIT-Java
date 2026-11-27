
import java.util.*;

class MatHang {
    private String ma, ten, donVi;
    private long donGia, soLuong;
    private long phiVanChuyen, thanhTien, giaBan;

    public MatHang(int stt, String ten, String donVi, long donGia, long soLuong) {
        this.ma = String.format("MH%02d", stt);
        this.ten = ten;
        this.donVi = donVi;
        this.donGia = donGia;
        this.soLuong = soLuong;

        tinhToan();
    }

    private void tinhToan() {
        phiVanChuyen = Math.round(donGia * soLuong * 0.05);

        thanhTien = Math.round(donGia * soLuong + phiVanChuyen);

        giaBan = (long) (Math.ceil(
                (thanhTien * 1.02 / soLuong) / 100.0
        ) * 100);
    }

    public long getGiaBan() {
        return giaBan;
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + donVi + " "
                + phiVanChuyen + " " + thanhTien + " " + giaBan;
    }
}

public class J05037 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = Integer.parseInt(sc.nextLine());

        ArrayList<MatHang> ds = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            String ten = sc.nextLine();
            String donVi = sc.nextLine();
            long donGia = Long.parseLong(sc.nextLine());
            long soLuong = Long.parseLong(sc.nextLine());

            ds.add(new MatHang(i, ten, donVi, donGia, soLuong));
        }

        ds.sort((a, b) -> Long.compare(b.getGiaBan(), a.getGiaBan()));

        for (MatHang x : ds) {
            System.out.println(x);
        }
    }
}
