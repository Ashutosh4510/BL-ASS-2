import java.util.Scanner;
public class MaxHandshakes {
    public static int calc(int n) {
        return (n * (n - 1)) / 2;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int res = calc(num);
        System.out.println("Maximum number of handshakes: " + res);
        sc.close();
    }
}
