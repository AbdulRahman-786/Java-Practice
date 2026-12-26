
import java.util.*;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T-- > 0) {
            String J = sc.next();
            String S = sc.next();

            int count = 0;

            for (int i = 0; i < S.length(); i++) {
                if (J.indexOf(S.charAt(i)) != -1) {
                    count++;
                }
            }

            System.out.println(count);
        }

        sc.close();
    }
}
