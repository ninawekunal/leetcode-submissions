class Solution {
    public String reorganizeString(String s) {
        
        // Time: O(nlog)
        // Space: O(n) + O(n)
        
        // aab -> aba
        // aabbac -> ababaca
        
        // Map -> occurence of each char, Max-Heap -> Store max-occu char on top.
        
        Map<Character, Integer> countChar = new HashMap<>();
        
        // O(n)
        for(char c: s.toCharArray()){
            countChar.put(c, countChar.getOrDefault(c, 0) + 1);
        }
        
        // {'a': 2, 'b': 1}
        PriorityQueue<Character> maxHeap = new PriorityQueue<>((a, b) -> countChar.get(b) - countChar.get(a));
        
        // O(n)
        maxHeap.addAll(countChar.keySet());
        
        StringBuilder result = new StringBuilder();

        // O(nlogn)
        while(maxHeap.size() > 1){
            char first = maxHeap.poll();
            char second = maxHeap.poll();
            
            // append in resulting string
            result.append(first);
            result.append(second);
            
            // update the count of these characters in map.
            countChar.put(first, countChar.get(first) - 1);
            countChar.put(second, countChar.get(second) - 1);
            
            // put the item back in max heap to rearrange.
            if(countChar.get(first) > 0){
                maxHeap.add(first);
            }
            if(countChar.get(second) > 0){
                maxHeap.add(second);
            }
        }
        
        // Check for leftover elements in maxheap.
        while(maxHeap.size() > 0){
            char c = maxHeap.poll();
            if(countChar.get(c) > 1){
                return "";
            }
            else{
                result.append(c);
            }
        }
        // O(n)
        return result.toString();
    }
}