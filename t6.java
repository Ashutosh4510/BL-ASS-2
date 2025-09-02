import java.util.Scanner;
public class SumNatural {
    public static int calc(int n) {
        int s = 0;
        for (int i = 1; i <= n; i++) {
            s += i;
        }
        return s;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int res = calc(num);
        System.out.println("Sum of " + num + " natural numbers: " + res);
        sc.close();
    }
}
