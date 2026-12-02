import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int t=Integer.parseInt(sc.nextLine());
        while(t-->0){
            String s=sc.nextLine();
            String[] a=s.split(" ");
            for(int i=0;i<a.length;i++){
                if(!a[i].equals(a[i].toUpperCase())){
                    a[i]=a[i].substring(0,1).toUpperCase()+a[i].substring(1).toLowerCase();
                }
            }
            System.out.println(String.join(" ",a));
        }
    }
}