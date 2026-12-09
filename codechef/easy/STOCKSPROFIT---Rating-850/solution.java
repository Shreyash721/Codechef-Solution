 public static int findMaxProfit(int[] prices) {
        int max=0;
        for(int i=0;i<prices.length;i++){
            int b=prices[i];
            for(int j=i;j<prices.length;j++){
                int d=prices[j]-b;
                max=Math.max(max,d);
            }
        }
        return max;
    }