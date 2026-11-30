
import java.util.*;

public class Main {
    static int largest(int[] h) {
        Stack<Integer> st = new Stack<>();
        int ans = 0;
        int n = h.length;

        for(int i = 0; i <= n; i++) {
            int cur = (i == n) ? 0 : h[i];

            while(!st.isEmpty() && h[st.peek()] > cur) {
                int ht = h[st.pop()];
                int w = st.isEmpty() ? i : i - st.peek() - 1;
                ans = Math.max(ans, ht * w);
            }

            st.push(i);
        }

        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        int[] h = new int[m];
        int ans = 0;

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                int x = sc.nextInt();

                if(x == 1) h[j]++;
                else h[j] = 0;
            }

            ans = Math.max(ans, largest(h));
        }

        System.out.println(ans);
    }
}
