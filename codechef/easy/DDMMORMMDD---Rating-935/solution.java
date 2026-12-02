import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int x=sc.nextInt();
            String s=sc.next();
            int a=0,b=0;
            for(char c:s.toCharArray()){
                if(c=='C') a+=2;
                else if(c=='N') b+=2;
                else{
                    a++;
                    b++;
                }
            }
            if(a>=b) System.out.println((a==b?55:60)*x);
            else System.out.println(40*x);
        }
    }
}