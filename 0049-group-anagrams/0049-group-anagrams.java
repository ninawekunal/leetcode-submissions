class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> result = new ArrayList<>();
        Map<String, List<String>> map = new HashMap<>();

        for (String str: strs) {
            String sortedString = sortString(str);
            List<String> anagrams;
            System.out.println("sorted string is: " + sortedString);
            

            if (map.containsKey(sortedString)) {
                anagrams = map.get(sortedString);
                
            } else {
                anagrams = new ArrayList<>();
            }
            anagrams.add(str);
            map.put(sortedString, anagrams);
        }
        for (List<String> anagram: map.values()) {
            result.add(anagram);
        }
        return result;
    }

    public String sortString(String s) {
        char[] chArr = s.toCharArray();
        Arrays.sort(chArr);
        return Arrays.toString(chArr);
    }
}