class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        map.put(0,1);
        int ans = 0;
        int prefixSum = 0;
        for(int num : nums){
            prefixSum+=num;
            int rem = (prefixSum % k + k) % k;
            if(!map.containsKey(rem)){
                map.put(rem,1);
            }else{
                ans+=map.get(rem);
                map.put(rem, map.getOrDefault(rem,0)+1);
            }
        }
        return ans;
    }
}