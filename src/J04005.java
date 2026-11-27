
import java.util.Scanner;

class ThiSinh {
    private String hoTen, ngaySinh;
    private float diem1, diem2, diem3, tongDiem;

    public ThiSinh(String hoTen, String ngaySinh,
                   float diem1, float diem2, float diem3) {
        this.hoTen = hoTen;
        this.ngaySinh = ngaySinh;
        this.diem1 = diem1;
        this.diem2 = diem2;
        this.diem3 = diem3;

        tongDiem = diem1 + diem2 + diem3;
    }

    @Override
    public String toString() {
        return hoTen + " " + ngaySinh + " "
                + String.format("%.1f", tongDiem);
    }
}

public class J04005 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String hoTen = sc.nextLine();
        String ngaySinh = sc.nextLine();

        float d1 = sc.nextFloat();
        float d2 = sc.nextFloat();
        float d3 = sc.nextFloat();

        ThiSinh ts = new ThiSinh(hoTen, ngaySinh, d1, d2, d3);

        System.out.println(ts);
    }
}
