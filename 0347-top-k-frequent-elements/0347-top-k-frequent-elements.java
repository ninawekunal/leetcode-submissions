class Solution {
    class Element {
        int val;
        int freq;
        public Element(int val) {
            this.val = val;
            this.freq = 1;
        }
        public Element(int val, int freq) {
            this.val = val;
            this.freq = freq;
        }
    }
    public int[] topKFrequent(int[] nums, int k) {
        PriorityQueue<Element> frequentElements = new PriorityQueue<>((a, b) -> b.freq - a.freq);
        Map<Integer, Integer> counts = new HashMap<>();

        for (int num: nums) counts.put(num, counts.getOrDefault(num, 0) + 1);
        for (Map.Entry<Integer, Integer> entry: counts.entrySet()) {
            frequentElements.add(new Element(entry.getKey(), entry.getValue()));
        }

        int[] res = new int[k];
        int i = 0;
        while (i < k && frequentElements.size() > 0) res[i++] = frequentElements.poll().val;
        return res;
    }
}