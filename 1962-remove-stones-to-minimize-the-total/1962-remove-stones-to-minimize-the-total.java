class Solution {
    public int minStoneSum(int[] piles, int k) {
        
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        for (int pile: piles) maxHeap.add(pile);

        int i = 0;
        while (i < k) {
            //System.out.println("heap is: " + maxHeap.toString());
            double heaviest = maxHeap.poll();
            int div = (int) Math.ceil(heaviest / 2);
            //System.out.println("pulling out heaviest: " + heaviest + ", putting back into heap: " + div);
            maxHeap.add(div);
            i++;
        }
        
        int totalSum = 0;
        while (!maxHeap.isEmpty()) {
            totalSum += maxHeap.poll();
        }
        return totalSum;
    }
}