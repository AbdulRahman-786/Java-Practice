
import java.util.*;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T-- > 0) {
            String S = sc.next();

            int balance = 0;
            int maxLength = 0;

            for (int i = 0; i < S.length(); i++) {

                if (S.charAt(i) == '<') {
                    balance++;
                } else {
                    balance--;
                }

                if (balance < 0) {
                    break;
                }

                if (balance == 0) {
                    maxLength = i + 1;
                }
            }

            System.out.println(maxLength);
        }

        sc.close();
    }
}
