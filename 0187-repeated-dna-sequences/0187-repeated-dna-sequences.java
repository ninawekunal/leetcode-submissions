class Solution {
    public List<String> findRepeatedDnaSequences(String s) {

        /**
            n = len of string s
            k = 10 = length of 1 subseq
            m = number of subsequences in 1 string of size n? = floor(n/k)
            space = unique subsequences stored = O(m), if running this method for t different strings, space = O(m * t), excluding the result list

            time = O(m) to extract m substrings, and O(m) to build the result list.
         */

        // subSeq -> count -> Will store all the unique subsequences in that main string of length n
        // # subsequences that can be stored? 
        // 
        Map<String, Integer> counts = new HashMap<>();

        //  time = O(n) to go through the entire string.
        // 
        for (int i = 0; i <= s.length() - 10; i++) {
            String subSeq = s.substring(i, i + 10); 
            counts.put(subSeq, counts.getOrDefault(subSeq, 0) + 1);
        }

        List<String> res = new ArrayList<>();
        for (String seq: counts.keySet()) {
            if (counts.get(seq) > 1) res.add(seq);
        }
        return res;
    }
}