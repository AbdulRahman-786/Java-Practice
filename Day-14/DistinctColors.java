import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
	    Scanner sc = new Scanner(System.in);
	     int T= sc.nextInt();
	     while(T-->0){
	         int N=sc.nextInt();
	        
	         int[] Arr= new int[N];
	         for(int i = 0; i<N; i++){
	             Arr[i] = sc.nextInt();
	             
	             
	             
	         }
	         int max=Arr[0];
	         for(int i=1;i<Arr.length;i++){
	             if(Arr[i]>max){
	                 max=Arr[i];
	             }
	         }
	         System.out.println(max);
	         
	         
	   
	}
}
}