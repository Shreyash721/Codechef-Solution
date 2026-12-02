import java.util.*;
class Codechef{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            int[] a=new int[n];
            for(int i=0;i<n;i++) a[i]=sc.nextInt();
            int count=0,ans=0;
            for(int i=0;i<n;i++){
                int b=sc.nextInt();
                if(a[i]>0 && b>0){
                    count++;
                    ans=Math.max(ans,count);
                }
                else count=0;
            }
            System.out.println(ans);
        }
    }
}