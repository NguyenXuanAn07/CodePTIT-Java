
import java.util.Scanner;

class PhanSo {
    private long tuSo, mauSo;

    public PhanSo(long tuSo, long mauSo) {
        this.tuSo = tuSo;
        this.mauSo = mauSo;
    }

    private long gcd(long a, long b) {
        while (b != 0) {
            long r = a % b;
            a = b;
            b = r;
        }
        return a;
    }

    public PhanSo cong(PhanSo p) {
        long tu = this.tuSo * p.mauSo + this.mauSo * p.tuSo;
        long mau = this.mauSo * p.mauSo;

        long g = gcd(tu, mau);

        return new PhanSo(tu / g, mau / g);
    }

    @Override
    public String toString() {
        return tuSo + "/" + mauSo;
    }
}

public class J04004 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long a = sc.nextLong();
        long b = sc.nextLong();
        long c = sc.nextLong();
        long d = sc.nextLong();

        PhanSo p = new PhanSo(a, b);
        PhanSo q = new PhanSo(c, d);

        PhanSo tong = p.cong(q);

        System.out.println(tong);
    }
}
