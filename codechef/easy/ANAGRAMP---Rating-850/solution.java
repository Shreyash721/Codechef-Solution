import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		while(t-->0){
		    String s1=sc.next();
		    char[]arr=s1.toCharArray();
		    Arrays.sort(arr);
		    String s2=sc.next();
		    char[]arr1=s2.toCharArray();
		    Arrays.sort(arr1);
		    
		    System.out.println(Arrays.equals(arr,arr1)?"YES":"NO");
		}

	}
}
