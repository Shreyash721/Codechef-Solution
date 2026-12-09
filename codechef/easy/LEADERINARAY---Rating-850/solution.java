class Solution {
    public List<Integer> findLeaders(int[] nums) {
        List<Integer> ans=new ArrayList<>();
        int max=Integer.MIN_VALUE;

        for(int i=nums.length-1;i>=0;i--){
            if(nums[i]>max){
                ans.add(nums[i]);
                max=nums[i];
            }
        }

        Collections.reverse(ans);
        return ans;
    }
}