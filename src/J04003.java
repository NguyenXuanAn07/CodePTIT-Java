
import java.util.Scanner;

class PhanSo {
    private long tuSo;
    private long mauSo;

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

    public void rutGon() {
        long g = gcd(tuSo, mauSo);
        tuSo /= g;
        mauSo /= g;
    }

    public void inPhanSo() {
        System.out.println(tuSo + "/" + mauSo);
    }
}

public class J04003 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long a = sc.nextLong();
        long b = sc.nextLong();

        PhanSo p = new PhanSo(a, b);

        p.rutGon();
        p.inPhanSo();
    }
}
