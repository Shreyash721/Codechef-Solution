import java.util.*;

class Codechef {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();

        while(t-->0){
            int n=sc.nextInt();
            int[] a=new int[n];
            for(int i=0;i<n;i++)a[i]=sc.nextInt();

            int ans=0,prev=0;
            for(int i=0;i<n;i++){
                int b=sc.nextInt();
                if(b<=a[i]-prev)ans++;
                prev=a[i];
            }
            System.out.println(ans);
        }
    }
}