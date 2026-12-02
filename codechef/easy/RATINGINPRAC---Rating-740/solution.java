import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            int prev=sc.nextInt();
            boolean flag=true;
            for(int i=1;i<n;i++){
                int x=sc.nextInt();
                if(x<prev) flag=false;
                prev=x;
            }
            System.out.println(flag?"Yes":"No");
        }
    }
}