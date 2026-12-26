import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    public static void main(String[] args) throws java.lang.Exception
    {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0)
        {
            int n = sc.nextInt();

            HashMap<Integer, Integer> map = new HashMap<>();
            boolean valid = true;

            for (int i = 0; i < 2 * n; i++)
            {
                int num = sc.nextInt();

                int count = map.getOrDefault(num, 0) + 1;
                map.put(num, count);

                if (count > 2)
                {
                    valid = false;
                }
            }

            System.out.println(valid ? "Yes" : "No");
        }

        sc.close();
    }
}