class Solution {
    public String removeDuplicateLetters(String s) {
        Stack<Character> stack = new Stack();

        Map<Character, Integer> lastOccurrenceOfChar = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);
            lastOccurrenceOfChar.put(current, i);
        }
        Set<Character> seen = new HashSet<>();
        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);
            if (seen.contains(current)) continue;

            while (!stack.isEmpty() && current < stack.peek() && (lastOccurrenceOfChar.get(stack.peek()) > i) ) {
                char top = stack.pop();
                seen.remove(top);
            }
            stack.push(current);
            seen.add(current);
        }

        StringBuilder result = new StringBuilder();
        for (char ch: stack) {
            result.append(ch);
        }
        return result.toString();
    }
}