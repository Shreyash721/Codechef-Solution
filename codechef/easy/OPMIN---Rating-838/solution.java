class Solution {
    public int countNonMinimum(int[] nums) {
        int min=Integer.MAX_VALUE;
        for(int x:nums) min=Math.min(min,x);
        int ans=0;
        for(int x:nums){
            if(x>min) ans++;
        }
        return ans;
    }
}