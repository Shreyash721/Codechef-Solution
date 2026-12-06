import java.util.*;
class Codechef{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        boolean[] arr=new boolean[26];
        for(int i=0;i<s.length();i++)arr[s.charAt(i)-'a']=true;
        int n=sc.nextInt();
        while(n-->0){
            String w=sc.next();
            boolean ok=true;
            for(int i=0;i<w.length();i++){
                if(!arr[w.charAt(i)-'a']){
                    ok=false;
                    break;
                }
            }
            System.out.println(ok?"Yes":"No");
        }
    }
}