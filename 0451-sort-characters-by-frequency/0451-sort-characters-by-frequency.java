class Solution {
    public String frequencySort(String s) {
        HashMap<Character, Integer> hash = new HashMap<Character, Integer>();
        
        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            hash.put(c, hash.getOrDefault(c, 0) + 1);
        }
        
        PriorityQueue<Character> maxHeap = new PriorityQueue<Character>((a, b)-> hash.get(b) - hash.get(a));
        
        for(char c : hash.keySet()){
            maxHeap.add(c);
        }
        
        StringBuilder res = new StringBuilder();
        while(maxHeap.size() > 0){
            char ch = maxHeap.poll();
            int f = hash.get(ch);
            while(f>0){
                res.append(ch);
                f--;
            }
        }
        return res.toString();
    }
}