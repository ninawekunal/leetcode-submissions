class Solution {
    public int findLeastNumOfUniqueInts(int[] arr, int k) {
        // {1:1, 3:3}
        // {1, 3}
        
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int num: arr){
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        
        
        PriorityQueue<Integer> heap = new PriorityQueue<>((a, b) -> (map.get(a) - map.get(b)));
        heap.addAll(map.keySet());
        
        for(int i = 0; i < k; i++){
            int element = heap.poll();
            if(map.get(element) > 1){
                // > 1
                map.put(element, map.get(element) - 1);
                heap.add(element);
            }
        }
        
        return heap.size();
    }
}