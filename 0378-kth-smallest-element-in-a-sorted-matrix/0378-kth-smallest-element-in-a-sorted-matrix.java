class Solution {
    class Element { 
        int val, row, col;
        public Element (int val, int row, int col) {
            this.val = val;
            this.row = row;
            this.col = col;
        }
    }
    public int kthSmallest(int[][] matrix, int k) {
        // m x n matrix, we can traverse as a 1D matrix using the properties:
        /**
            m = 3 x 3
            row = i / m 
            col = i % n
            so, the 2nd element in that array = (i-1/m, i-1%n) -> (1/3, 1%3) = (0, 1) 
            so, the kth smallest element = k-1/m, k-1%1n = 7-1/3, 7-1/3 = (2,1)
         */
        int n = matrix.length;
        PriorityQueue<Element> minHeap = new PriorityQueue<>((a, b)-> a.val - b.val);
        // push the first element of each list on to the heap

        for (int i = 0; i < n; i++) minHeap.add(new Element(matrix[i][0], i, 0));

        for (int p = 0; p < k-1; p++) {
            Element element = minHeap.poll();
            if (element.col + 1 < n) {
                minHeap.add(new Element(matrix[element.row][element.col + 1], element.row, element.col + 1));
            }
        }

        // then we process them in order and only process k elements at a time.
        return minHeap.poll().val;
    }
}