
import java.util.*;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int K = sc.nextInt();

        String S = sc.next();

        long[][] pairs = new long[26][26];
        int[] seen = new int[26];

        for (int i = 0; i < N; i++) {
            int current = S.charAt(i) - 'a';

            for (int j = 0; j < 26; j++) {
                pairs[j][current] += seen[j];
            }

            seen[current]++;
        }

        long answer = 0;

        for (int i = 0; i < K; i++) {
            String pair = sc.next();

            int A = pair.charAt(0) - 'a';
            int B = pair.charAt(1) - 'a';

            answer += pairs[A][B];
        }

        System.out.println(answer);

        sc.close();
    }
}
