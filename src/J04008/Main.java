package J04008;

import java.util.Scanner;

// Khai báo lớp Point theo đúng UML
class Point {
    private double x;
    private double y;

    // Tạo đối tượng mặc định
    public Point() {
        this.x = 0;
        this.y = 0;
    }

    // Tạo đối tượng có tọa độ trong tham số
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // Tạo đối tượng là bản sao của đối tượng trong tham số
    public Point(Point p) {
        this.x = p.x;
        this.y = p.y;
    }

    // Trả về tọa độ X
    public double getX() {
        return x;
    }

    // Trả về tọa độ Y
    public double getY() {
        return y;
    }

    // Trả về khoảng cách từ điểm này tới điểm thứ hai
    public double distance(Point secondPoint) {
        return Math.sqrt(Math.pow(this.x - secondPoint.x, 2) + Math.pow(this.y - secondPoint.y, 2));
    }

    // Trả về khoảng cách giữa hai điểm (phương thức static vì được gạch chân trong mô tả)
    public static double distance(Point p1, Point p2) {
        return Math.sqrt(Math.pow(p1.x - p2.x, 2) + Math.pow(p1.y - p2.y, 2));
    }

    // Chuyển một đối tượng về dạng xâu ký tự
    @Override
    public String toString() {
        return "(" + this.x + ", " + this.y + ")";
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Đọc số lượng bộ test
        if (sc.hasNextInt()) {
            int t = sc.nextInt();

            while (t-- > 0) {
                // Đọc tọa độ của 3 điểm
                double x1 = sc.nextDouble();
                double y1 = sc.nextDouble();
                double x2 = sc.nextDouble();
                double y2 = sc.nextDouble();
                double x3 = sc.nextDouble();
                double y3 = sc.nextDouble();

                // Tạo các đối tượng Point
                Point p1 = new Point(x1, y1);
                Point p2 = new Point(x2, y2);
                Point p3 = new Point(x3, y3);

                // Tính độ dài 3 cạnh của tam giác
                double a = p1.distance(p2);
                double b = p2.distance(p3);
                double c = p3.distance(p1);

                // Kiểm tra điều kiện tạo thành tam giác (tổng 2 cạnh bất kỳ lớn hơn cạnh còn lại)
                if (a + b > c && a + c > b && b + c > a) {
                    double perimeter = a + b + c;
                    // In chu vi làm tròn đến 3 chữ số thập phân
                    System.out.printf("%.3f\n", perimeter);
                } else {
                    // Nếu không thỏa mãn điều kiện, in INVALID
                    System.out.println("INVALID");
                }
            }
        }
    }
}