import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            String s=sc.next();
            int d=Integer.parseInt(s.substring(0,2));
            int m=Integer.parseInt(s.substring(3,5));
            boolean a=d>=1&&d<=31&&m>=1&&m<=12;
            boolean b=d>=1&&d<=12&&m>=1&&m<=31;
            if(a&&b) System.out.println("BOTH");
            else if(a) System.out.println("DD/MM/YYYY");
            else System.out.println("MM/DD/YYYY");
        }
    }
}