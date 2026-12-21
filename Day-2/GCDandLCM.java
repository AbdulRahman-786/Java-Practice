
import java.util.*;

class Codechef {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T > 0) {

            int X = sc.nextInt();
            int Y = sc.nextInt();
            int K = sc.nextInt();

            int a = X;
            int b = Y;

            while (b != 0) {
                int temp = b;
                b = a % b;
                a = temp;
            }

            int gcd = a;
            int min = Math.min(X, Y);

            if (K == 1) {
                System.out.println(gcd + min);
            }
            else {
                System.out.println(2 * gcd);
            }

            T--;
        }

        sc.close();
    }
}
