import java.util.*;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T-- > 0) {
            int N = sc.nextInt();

            int[] S = new int[N];

            for (int i = 0; i < N; i++) {
                S[i] = sc.nextInt();
            }

            Arrays.sort(S);

            int min = Integer.MAX_VALUE;

            for (int i = 1; i < N; i++) {
                int diff = S[i] - S[i - 1];

                if (diff < min) {
                    min = diff;
                }
            }

            System.out.println(min);
        }

        sc.close();
    }
}
