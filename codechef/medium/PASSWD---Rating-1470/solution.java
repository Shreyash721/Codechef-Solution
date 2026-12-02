import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            String s=sc.next();
            boolean lo=false,up=false,di=false,sp=false;
            for(int i=0;i<s.length();i++){
                char c=s.charAt(i);
                if(c>='a'&&c<='z') lo=true;
                if(i>0&&i<s.length()-1){
                    if(c>='A'&&c<='Z') up=true;
                    if(c>='0'&&c<='9') di=true;
                    if("@#%&?".indexOf(c)!=-1) sp=true;
                }
            }
            System.out.println(s.length()>=10&&lo&&up&&di&&sp?"YES":"NO");
        }
    }
}