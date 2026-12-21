
import java.util.*;

class Codechef {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T > 0) {

            int N = sc.nextInt();
            int reverse = 0;

            while (N > 0) {
                int digit = N % 10;
                reverse = reverse * 10 + digit;
                N = N / 10;
            }

            System.out.println(reverse);

            T--;
        }

        sc.close();
    }
}
