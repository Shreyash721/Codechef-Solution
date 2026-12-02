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
	        boolean[] l=new boolean[n+1];
	        for(int k=1;k<=n;k++){
	            for(int j=k;j<=n;j+=k){
	                l[j]=!l[j];
	            }
	            if(l[k] && k<n){
	                l[k+1]=!l[k+1];
	            }
	            
	        }
	        
	        int c=0;
	        for(int i=1;i<=n;i++){
	            if(l[i]) c++;
	            
	        }
	        System.out.println(c);
	    }

	}
}
