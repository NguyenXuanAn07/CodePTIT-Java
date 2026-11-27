
import java.util.*;

class SinhVien {
    private String ten;
    private int C;
    private long T;

    public SinhVien(String ten, int C, long T) {
        this.ten = ten;
        this.C = C;
        this.T = T;
    }

    public int getC() {
        return C;
    }

    public long getT() {
        return T;
    }

    public String getTen() {
        return ten;
    }

    @Override
    public String toString() {
        return ten + " " + C + " " + T;
    }
}

public class J05042 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = Integer.parseInt(sc.nextLine());

        ArrayList<SinhVien> ds = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String ten = sc.nextLine();
            int C = sc.nextInt();
            long T = sc.nextLong();
            sc.nextLine();

            ds.add(new SinhVien(ten, C, T));
        }

        ds.sort((a, b) -> {
            if (a.getC() != b.getC()) {
                return Integer.compare(b.getC(), a.getC());
            }

            if (a.getT() != b.getT()) {
                return Long.compare(a.getT(), b.getT());
            }

            return a.getTen().compareTo(b.getTen());
        });

        for (SinhVien sv : ds) {
            System.out.println(sv);
        }
    }
}
