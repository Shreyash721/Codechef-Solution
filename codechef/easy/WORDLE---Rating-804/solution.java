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
		    String s2=sc.next();
		    
		    String st="";
		    
		    int m=Math.min(s1.length(),s2.length());
		    int mx=Math.max(s1.length(),s2.length());
		    int d=mx-m;
		    
		    for(int i=0;i<m;i++){
		        if(s1.charAt(i)==s2.charAt(i)) st=st+"G";
		        else st+="B";
		    }
		    for(int i=0;i<d;i++){
		        st=st+"B";
		    }
		    System.out.println(st);
		    
		}
	}
}
