import java.util.*;

class Point {
    private double x, y;

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double distance(Point p) {
        return Math.sqrt((x - p.x) * (x - p.x)
                       + (y - p.y) * (y - p.y));
    }
}

public class M {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            Point A = new Point(sc.nextDouble(), sc.nextDouble());
            Point B = new Point(sc.nextDouble(), sc.nextDouble());
            Point C = new Point(sc.nextDouble(), sc.nextDouble());

            double a = B.distance(C);
            double b = C.distance(A);
            double c = A.distance(B);

            if (a + b <= c || a + c <= b || b + c <= a) {
                System.out.println("INVALID");
                continue;
            }

            double p = (a + b + c) / 2.0;
            double S = Math.sqrt(p * (p - a) * (p - b) * (p - c));

            double R = a * b * c / (4.0 * S);
            double areaCircle = Math.PI * R * R;

            System.out.printf("%.3f\n", areaCircle);
        }
    }
}