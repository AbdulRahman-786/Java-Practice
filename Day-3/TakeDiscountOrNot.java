import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    public static void main(String[] args) throws java.lang.Exception
    {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T-- > 0)
        {
            int x = sc.nextInt();

            int price = 100 - x;

            System.out.println(price);
        }

        sc.close();
    }
}