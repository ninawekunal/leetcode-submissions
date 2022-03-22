class Solution {
    public int subarraySum(int[] nums, int k) {
        // [1, 3, 3, 4, 5, 6] => k = 7 -> 3
        // {0: 2, 1: 1, 4: 1, 4: 1}
//         cumSum = 11 -> sum2 = k - sum1
        // sum2 = 11 - 7 = 4
        // Total = 1;
        
        int cumSum = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        
        int total = 0;
        for(int num: nums){
            cumSum += num;
            int sum2 = cumSum - k;
            if(map.containsKey(sum2)){
                total += map.get(sum2);
            }
            map.put(cumSum, map.getOrDefault(cumSum, 0) + 1);
        }
        return total;
        
    }
}