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
	      int[] a=new int[n];
	      
	      for(int i=0;i<n;i++){
	          a[i]=sc.nextInt();
	      }
	      
	      int ans=Integer.MAX_VALUE;
	      for(int i=0;i<n;i++){
	          int c=a[i];
	          for(int j=0;j<n;j++){
	              if(i!=j) c+=Math.min(a[j],2*a[i]);
	          }
	          ans=Math.min(ans,c);
	      }
	      System.out.println(ans);
	  }

	}
}
