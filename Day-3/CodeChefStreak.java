import java.io.*;

public class Main {

    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int t = Integer.parseInt(br.readLine().trim());

        while (t-- > 0) {

            int n = Integer.parseInt(br.readLine().trim());

            String[] a = br.readLine().trim().split("\\s+");
            String[] b = br.readLine().trim().split("\\s+");

            int om = 0, addy = 0;
            int maxOm = 0, maxAddy = 0;

            for (int i = 0; i < n; i++) {

                if (Integer.parseInt(a[i]) > 0) {
                    om++;
                } else {
                    om = 0;
                }

                if (om > maxOm) {
                    maxOm = om;
                }

                if (Integer.parseInt(b[i]) > 0) {
                    addy++;
                } else {
                    addy = 0;
                }

                if (addy > maxAddy) {
                    maxAddy = addy;
                }
            }

            if (maxOm > maxAddy) {
                System.out.println("OM");
            } else if (maxAddy > maxOm) {
                System.out.println("ADDY");
            } else {
                System.out.println("DRAW");
            }
        }
    }
}