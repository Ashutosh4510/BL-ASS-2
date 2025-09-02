import java.util.Scanner;
public class DivCalc {
    public static int[] findRemainderAndQuotient(int number, int divisor) {
        int q = number / divisor;
        int r = number % divisor;
        return new int[]{r, q};
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int d = sc.nextInt();
        int[] res = findRemainderAndQuotient(n, d);
        System.out.println("Quotient: " + res[1]);
        System.out.println("Remainder: " + res[0]);
        sc.close();
    }
}
