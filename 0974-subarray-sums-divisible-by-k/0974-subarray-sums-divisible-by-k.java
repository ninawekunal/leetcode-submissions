class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        // It's a counting problem.
        /**
            Since we need to count # subArrays that equal to a given condition.
            Contigous = next to each other.
            Condition = The sum of subArray [0..i] % k == 0;

            prefixSum[i] = sumElements[0..i]
            prefixSum[i-1] = prefixSum[i] - nums[i]
            nums[i] = prefixSum[i] - prefixSum[i-1]
            prefixSum[l-1] = prefixSum[r] - goal%k==0
            [0..l-1, l..r] 
            prefixSum[] = prefixSum[i] (cumSum until ith element) -

            0 = (prefixSum[r] - prefixSum[l-1])%k
            prefixSum[r]%k = prefixSum[l-1]%k
         */

         /**
            map<cumSum, frequencySeen> map
            prefixSum = 0, count = 0;
            map.put(0, 1)

            for (num: nums) {
                prefixSum += num;
                int rem = prefixSum%k;
                if (map contains (rem == 0)) {
                    count += map.get(rem)
                    map.put(rem, ExistingFreq++)
                } else {
                    map.put(rem, 1)
                }
            }
            return count
            []
          */
        
        Map<Integer, Integer> freq = new HashMap<>();
        int prefixSum = 0, count = 0;
        freq.put(0, 1);

        for (int num: nums) {
            prefixSum += num;
            int rem = prefixSum%k;
            rem = (rem + k)%k; //normalizing remainder
            count += freq.getOrDefault(rem, 0);
            freq.put(rem, freq.getOrDefault(rem, 0) + 1);
        }
        return count;
    }
}