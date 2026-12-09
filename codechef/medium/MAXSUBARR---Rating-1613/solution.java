import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();

        while(t-->0){
            int n=sc.nextInt();
            long[] a=new long[n];

            for(int i=0;i<n;i++)a[i]=sc.nextLong();

            int m=sc.nextInt();
            long sum=0;

           for(int i=0;i<m;i++){
               int x=sc.nextInt();
               if(x>0) sum+=x;
           }
           
           long max=0,curr=0;
           for(int i=0;i<n;i++){
               curr=Math.max(0,curr+a[i]);
               max=Math.max(curr,max);
           }

            System.out.println(max+sum);
        }
    }
}