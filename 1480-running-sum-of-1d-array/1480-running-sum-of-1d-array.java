class Solution {
    public int[] runningSum(int[] nums) {
        int n = nums.length-1;
        int i = 1;
        int prev = 0;
        while(i <= n){
            nums[i] = nums[i] + nums[prev];
            prev++;
            i++;
        }
        return nums;
    }
}