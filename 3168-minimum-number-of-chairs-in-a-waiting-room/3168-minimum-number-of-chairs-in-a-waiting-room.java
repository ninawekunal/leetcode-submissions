class Solution {
    public int minimumChairs(String s) {
        int chairsUsed = 0;
        int maxChairsUsed = 0;
        for (char c: s.toCharArray()) {
            if (c == 'E') chairsUsed++;
            else if (chairsUsed > 0) chairsUsed--;
            maxChairsUsed = Math.max(maxChairsUsed, chairsUsed);
            //System.out.println("char: " + c + " chairsUsedSoFar: " + chairsUsed);
        }
        return maxChairsUsed;
    }
}