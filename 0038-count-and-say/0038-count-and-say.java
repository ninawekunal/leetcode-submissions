class Solution {
    Map<Integer, String> rles = new HashMap<>();
    public String countAndSay(int n) {
        if (n == 1) return "1";
        return encode(countAndSay(n-1)); // 11
    }

    private String encode(String string) {
        StringBuilder rle = new StringBuilder();
        
        int i = 0;
        while (i < string.length()) {
            char ch = string.charAt(i);
            int j = i;
            while (j < string.length() && ch == string.charAt(j)) j++;
            rle.append(j - i).append(ch);
            i = j;
        }
        return rle.toString();
    }
}