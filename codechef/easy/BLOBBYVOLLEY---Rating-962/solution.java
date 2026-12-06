import java.util.*;
class Codechef{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            String s=sc.next();
            int a=0,b=0;
            char server='A';
            for(int i=0;i<n;i++){
                if(s.charAt(i)==server){
                    if(server=='A')a++;
                    else b++;
                }else server=s.charAt(i);
            }
            System.out.println(a+" "+b);
        }
    }
}