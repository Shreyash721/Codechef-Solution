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
		    for(int i=1;i<s.length();i+=2){
		        if(s.charAt(i-1)==s.charAt(i)){
		            flag=1;
		            break;
		        }
		    }
		    if(flag==1) System.out.println("No");
		    else System.out.println("Yes");
		    
		}

	}
}
