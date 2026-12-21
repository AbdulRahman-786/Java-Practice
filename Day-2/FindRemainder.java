
import java.util.*;

class Codechef {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T > 0) {

            int A = sc.nextInt();
            int B = sc.nextInt();

            int remainder = A % B;

            System.out.println(remainder);

            T--;
        }

        sc.close();
    }
}
