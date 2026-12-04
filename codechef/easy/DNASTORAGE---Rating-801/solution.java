import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            int n = scanner.nextInt();
            String s = scanner.next();
            
            String st="";
            for(int i=0;i<s.length();i+=2){
                if(s.charAt(i)=='0' && s.charAt(i+1)=='0') st=st+"A";
                if(s.charAt(i)=='1' && s.charAt(i+1)=='1') st=st+"G";
                if(s.charAt(i)=='0' && s.charAt(i+1)=='1') st=st+"T";
                if(s.charAt(i)=='1' && s.charAt(i+1)=='0') st=st+"C";
            }
            System.out.println(st);
        }
    }
}
