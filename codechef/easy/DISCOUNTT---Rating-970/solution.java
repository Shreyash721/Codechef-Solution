class Solution {
    public static String checkCoupon(int n,int x,int y,int[] prices){
    int total=0;
    int discount=0;

    for(int i=0;i<n;i++){
        total+=prices[i];
        if(prices[i]>y){
            discount+=prices[i]-y;
        }
    }

    if(x+discount<total)return "COUPON";
    return "NO COUPON";
}
}
