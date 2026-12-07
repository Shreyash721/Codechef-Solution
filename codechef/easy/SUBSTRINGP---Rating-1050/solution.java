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
		    int flag=0;
		    String s=sc.next();
		    String st=sc.next();
		    String ss=s+s;
		    if(ss.contains(st)) flag=1;
		    
		    if(flag==1) System.out.println("YES");
		    else System.out.println("NO");
		}

	}
}
