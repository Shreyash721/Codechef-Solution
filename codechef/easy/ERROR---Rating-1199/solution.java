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
		    String s=sc.next();
		    int flag=0;
		    if(s.length()<3){System.out.println("Bad");continue;}
		    for(int i=2;i<s.length();i+=3){
		        if((s.charAt(i-2)=='0' && s.charAt(i-1)=='1' && s.charAt(i)=='0') || (s.charAt(i-2)=='1' && s.charAt(i-1)=='0' && s.charAt(i)=='1')){
		            flag=1;
		            break;
		        }
		    }
		    int n=s.length()-1;
		    if(flag==0){
		        if((s.charAt(n-2)=='0' && s.charAt(n-1)=='1' && s.charAt(n)=='0') || (s.charAt(n-2)=='1' && s.charAt(n-1)=='0' && s.charAt(n)=='1')) flag=1;
		    }
		    
		    if(flag==1) System.out.println("Good");
		    else System.out.println("Bad");
		    
		}
		

	}
}
