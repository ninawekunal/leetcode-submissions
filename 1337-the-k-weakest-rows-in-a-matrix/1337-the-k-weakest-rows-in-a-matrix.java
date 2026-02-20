class Solution {
    class RowMeta {
        int soldierCount;
        int rowIndex;

        public RowMeta(int index, int soldierCount) {
            this.soldierCount = soldierCount;
            this.rowIndex = index;
        }

        @Override
        public String toString() {
            return "<row: " + rowIndex + ", soldierCount: " + soldierCount + ">";
        }
    }
    public int[] kWeakestRows(int[][] mat, int k) {
        int[] res = new int[k];
        PriorityQueue<RowMeta> minHeap = new PriorityQueue<>((a, b) -> {
            if (a.soldierCount != b.soldierCount) return a.soldierCount - b.soldierCount;
            return a.rowIndex - b.rowIndex;
        });
        int i = 0;
        for (int[] row: mat) {
            int soldierCount = 0;
            for (int col: row) {
                if (col == 1) soldierCount++;
            }
            minHeap.add(new RowMeta(i++, soldierCount));
        }
        // System.out.println("minHeap is: " + minHeap.toString());
        for (int j = 0; j < k; j++) res[j] = minHeap.poll().rowIndex;
        return res;
    }
}