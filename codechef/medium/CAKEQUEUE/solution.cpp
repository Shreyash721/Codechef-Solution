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
		    long[][] a=new long[n][2];
		    
		    for(int i=0;i<n;i++){
		        a[i][0]=sc.nextLong();
		        a[i][1]=i+1;
		    }
		    Arrays.sort(a,(x,y)->{
		        if(x[0]!=y[0])
		               return Long.compare(x[0],y[0]);
		        return Long.compare(x[1],y[1]);
		    });
		    
		    for(int i=0;i<n;i++){
		        System.out.println(a[i][1]+" ");
		    }
		    sSystem.out.println();
		}

	}
}
