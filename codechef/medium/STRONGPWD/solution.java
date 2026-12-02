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
		    int n=sc.nextInt();
		    String s=sc.next();
		    int c=0;
		    for(int i=0;i<n-2;){
		        if(s.charAt(i)==s.charAt(i+1) && s.charAt(i)==s.charAt(i+2)){
		            c++;
		            i+=3;
		        }
		        else i++;
		    }
		    
		    System.out.println(c);
		}

	}
}
