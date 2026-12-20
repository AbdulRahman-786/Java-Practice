import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{  static String sumit(int A,int B,int C){
    int sum=A+B;
      if(sum==C){
          return "YES";
      }else{
          return "NO";
      }
      
    
}
    
    
    
	public static void main (String[] args) throws java.lang.Exception
	{
	  Scanner sc=new Scanner(System.in);
	  int T=sc.nextInt();
	  while(T>0){
	      int A=sc.nextInt();
	      int B=sc.nextInt();
	      int C=sc.nextInt();
	      String res=sumit(A,B,C);
	      System.out.println(res);
	      T--;
	      
	      
	  }
		

	}
}

