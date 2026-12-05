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
		    int n=s.length();
		    String s1="";
		    String s2="";
		    if(n%2==0){
		        for(int i=0;i<=n/2-1;i++){
		            s1=s1+s.charAt(i);
		        }
		        for(int i=n/2;i<n;i++){
		            s2=s2+s.charAt(i);
		        }
		        
		        char[]a=s1.toCharArray();
		        char[]b=s2.toCharArray();
		        Arrays.sort(a);
		        Arrays.sort(b);
		        System.out.println(Arrays.equals(a,b)?"YES":"NO");
		    }
		    else{
		        for(int i=0;i<=n/2-1;i++){
		            s1=s1+s.charAt(i);
		        }
		        for(int i=n/2+1;i<n;i++){
		            s2=s2+s.charAt(i);
		        }
		        
		        char[]a=s1.toCharArray();
		        char[]b=s2.toCharArray();
		        Arrays.sort(a);
		        Arrays.sort(b);
		        System.out.println(Arrays.equals(a,b)?"YES":"NO");
		        
		    }
		}

	}
}
