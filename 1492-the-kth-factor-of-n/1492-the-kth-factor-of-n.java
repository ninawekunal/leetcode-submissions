class Solution {
    public int kthFactor(int n, int k) {
        
        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                // it's a factor
                k--;
                if (k == 0) {
                    // this is the kth factor
                    return i;
                }
            }
        }
        return -1;
    }
}