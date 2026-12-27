class Solution {
    public int largestAltitude(int[] gain) {
        int i = 1, prev = 0;
        int n = gain.length;
        int[] nums = new int[n+1];
        while(i <= nums.length-1){
            nums[i] = nums[i-1] + gain[prev++];
            i++;
        }

        int max = Integer.MIN_VALUE;
        for(int num : nums){
            max = Math.max(max,num);
        }
        return max;
    }
}