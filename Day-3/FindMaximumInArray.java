
import java.util.*;

class Codechef {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T > 0) {

            int N = sc.nextInt();

            int max = 0;

            for (int i = 0; i < N; i++) {

                int height = sc.nextInt();

                if (height > max) {
                    max = height;
                }
            }

            System.out.println(max);

            T--;
        }

        sc.close();
    }
}
