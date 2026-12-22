import java.util.*;

class Codechef
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0)
        {
            int n = sc.nextInt();
            int m = sc.nextInt();

            int total = (n * 2) + (m * 4);

            System.out.println(total);
        }

        sc.close();
    }
}