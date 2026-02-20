class Solution {
    public int lastStoneWeight(int[] stones) {
        if (stones.length == 1) return stones[0];
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for (int stone: stones) maxHeap.add(stone);

        while (maxHeap.size() > 1) {
            int stone1 = maxHeap.poll();
            int stone2 = maxHeap.poll();
            int smashRes = stone1 - stone2;
            if (smashRes == 0) continue;
            else maxHeap.add(smashRes);
        }
        return maxHeap.isEmpty() ? 0: maxHeap.poll();
    }
}