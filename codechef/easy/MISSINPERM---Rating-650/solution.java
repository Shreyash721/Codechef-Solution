class Solution {
    public int missingNumber(int[] nums) {
        Arrays.sort(nums);
        int max=Arrays.stream(nums).max().getAsInt();
        for(int i=0;i<=max;i++){
            if(nums[i]!=i) return i;
        }
        return nums.length;
    }
}

