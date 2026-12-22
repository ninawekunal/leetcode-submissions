class Solution {
    public String rankTeams(String[] votes) {
        Map<Character, int[]> teamVotes = new HashMap<>();

        for (String vote: votes) {
            for (int i = 0; i < vote.length(); i++) {
                char ch = vote.charAt(i);
                if (!teamVotes.containsKey(ch)) {
                    teamVotes.put(ch, new int[26]);
                }
                teamVotes.get(ch)[i] += 1;
            }
        }
        List<Character> res = new ArrayList<>(teamVotes.keySet());
        Collections.sort(res, (a, b) -> {
            int i = 0;
            int[] aCounts = teamVotes.get(a);
            int[] bCounts = teamVotes.get(b);
            while (i < aCounts.length && aCounts[i] == bCounts[i]) {
                i++;
            }
            if (i == aCounts.length) {
                return Character.compare(a, b);
            }
            return Integer.compare(bCounts[i], aCounts[i]);
        });
        StringBuilder result = new StringBuilder();
        for (char ch: res) result.append(ch);
        return result.toString();
    }
}