class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int count = 0;
        int countSum = 0;
        map.put(0,1);
        for (int num : nums){
            countSum += num;
            if(map.containsKey(countSum - k)){
                count+= map.get(countSum - k);
            }
            map.put(countSum, map.getOrDefault(countSum ,  0) + 1);
        }
        return count;
    }
}