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
		    int x=sc.nextInt();
		    int y=sc.nextInt();
		    long[] a=new long[n+1];
		    int[] b=new int[n+1];
		    int[] p=new int[n+1];
		    for(int i=1;i<=n;i++){
		        a[i]=sc.nextLong();
		    }
		    for(int i=1;i<=n;i++){
		        b[i]=sc.nextInt();
		        p[b[i]]=i;
		        
		    }
		    int low=Math.min(b[x],b[y]);
		    int high=Math.max(b[x],b[y]);
		    long ans=a[x]*a[y];
		    
		    for(int i=1;i<=n;i++){
		        if(i==x || i==y) continue;
		        if(b[i]>low && b[i]<high){
		            ans+=a[i]*(a[x]+a[y]);
		        }
		    }
		    System.out.println(ans);
		}

	}
}
