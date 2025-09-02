import java.util.Scanner;
public class TriangularRun {
    public static double rounds(double a, double b, double c) {
        double peri = a + b + c;
        return 5000 / peri;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double x = sc.nextDouble();
        double y = sc.nextDouble();
        double z = sc.nextDouble();
        double res = rounds(x, y, z);
        System.out.println("Rounds needed: " + res);
        sc.close();
    }
}
