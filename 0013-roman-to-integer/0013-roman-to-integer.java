class Solution {
    public int romanToInt(String s) {
        Map<Character, Integer> map = Map.of(
            'I', 1,
            'V', 5,
            'X', 10,
            'L', 50,
            'C', 100,
            'D', 500,
            'M', 1000
        );

        int sum = 0;
        for (int i = 0; i < s.length(); i++) {
            int currentNum = map.get(s.charAt(i));
            int nextNum = (i+1 < s.length()) ? map.get(s.charAt(i+1)): 0;

            if (currentNum < nextNum) {
                // Subtract
                sum -= currentNum;
            } else {
                sum += currentNum;
            }
        }

        return sum;
    }
}