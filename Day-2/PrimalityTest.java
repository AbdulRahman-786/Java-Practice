
import java.util.*;

class Codechef {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T > 0) {

            int N = sc.nextInt();
            boolean prime = true;

            if (N == 1) {
                prime = false;
            }
            else {
                for (int i = 2; i <= Math.sqrt(N); i++) {

                    if (N % i == 0) {
                        prime = false;
                        break;
                    }
                }
            }

            if (prime) {
                System.out.println("yes");
            }
            else {
                System.out.println("no");
            }

            T--;
        }

        sc.close();
    }
}
