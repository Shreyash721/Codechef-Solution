import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef{
    public static void main(String[] args)throws java.lang.Exception{
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            char[] s=sc.next().toCharArray();
            int i=s.length-1;
            while(i>=0&&s[i]=='9'){
                s[i]='0';
                i--;
            }
            if(i<0)System.out.println("1"+new String(s));
            else{
                s[i]++;
                System.out.println(new String(s));
            }
        }
    }
}