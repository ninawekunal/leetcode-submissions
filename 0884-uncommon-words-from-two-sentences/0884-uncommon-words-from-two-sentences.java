class Solution {
    public String[] uncommonFromSentences(String s1, String s2) {
        //  s1 = "this apple is sweet", s2 = "this apple is sour"
        // {sweet: 1, sour: 1}
        // 1. Split the first string and iterate over this string array.
        // 2. Count the occurences of each word in string 1.
        // 3. Split the second string and iterate over this string array.
        // 4. If we see a word is in the map, decrease the count.
            // a. if count < 1 -> remove it.
        // 5. Lastly, iterate over the map and store all words with count = 1
        // Time: O(n) + O(n) + O(n)
        // Space: O(k) + O(l) -> k and l are # words in s1 and s2.
        
        HashMap<String, Integer> map = new HashMap<>();
        String[] s1_words = s1.split(" ");
        String[] s2_words = s2.split(" ");
        
        for(String word: s1_words){
            map.put(word, map.getOrDefault(word, 0) + 1);
        }
        
        for(String word: s2_words){
            map.put(word, map.getOrDefault(word, 0) + 1);
        }
        
        // Iterate once to find the size
        int size = 0;
        for(String word: map.keySet()){
            if(map.get(word) == 1){
                size++;
            }
        }
        String[] result = new String[size];
        int i = 0;
        for(String word: map.keySet()){
            if(map.get(word) == 1){
                result[i++] = word;
            }
        }
        return result;
    }
}