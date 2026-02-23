class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int windowSize = s1.length();
        
        Map<Character, Integer> s1CharCount = getCharacterCount(s1);

        for (int i = 0; i <=s2.length()-windowSize; i++) {
            
            Map<Character, Integer> windowCharCount = getCharacterCount(s2.substring(i, i+windowSize));
           // System.out.println("checking window from: " + i + " -> " + (i+windowSize) + " windowCharCount: " + windowCharCount);
            if (areMapsSame(s1CharCount, windowCharCount)) return true; 
        }
        return false;
        
    }

    private Map<Character, Integer> getCharacterCount (String subString) {
        Map<Character, Integer> characterCount = new HashMap<>();
        for (char ch: subString.toCharArray()) characterCount.put(ch, characterCount.getOrDefault(ch, 0) + 1);
        return characterCount;
    }
    
    private boolean areMapsSame(Map<Character, Integer> map1, Map<Character, Integer> map2) {
        if (map1.size() != map2.size()) return false;
        for (Map.Entry<Character, Integer> entry: map1.entrySet()) {
            char ch = entry.getKey();
            int count = entry.getValue();
            if (!map2.containsKey(ch)) return false;
            int countInMap2 = map2.get(ch);
            if (count != countInMap2) return false;
        }
        return true;
    }
}