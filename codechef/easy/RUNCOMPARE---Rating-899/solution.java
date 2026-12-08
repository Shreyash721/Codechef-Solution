import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            int n = scanner.nextInt();
            int[] a = new int[n];
            int[] b = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = scanner.nextInt();
            }

            for (int i = 0; i < n; i++) {
                b[i] = scanner.nextInt();
            }

            int c=0;

            for(int i=0;i<n;i++){
                int ha=0;
                int hb=0;

                if(b[i]<=2*a[i]) ha=1;
                if(a[i]<=2*b[i]) hb=1;

                if(ha==1 && hb==1) c++;
            }

            System.out.println(c);
        }
    }
}