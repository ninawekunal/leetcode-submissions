class Solution {
    public int minStoneSum(int[] piles, int k) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a, b) -> Integer.compare(b, a));

        for (int pile: piles) maxHeap.add(pile);

        while(!maxHeap.isEmpty()) {
            if (k == 0) {
                break;
            }
            int pile = maxHeap.poll();
            pile = (int) Math.ceil(((double) pile) / 2);
            maxHeap.offer(pile);
            k--;
        }
        int sum = 0;
        for (int pile: maxHeap) {
            sum += pile;
        }
        return sum;
    }
}