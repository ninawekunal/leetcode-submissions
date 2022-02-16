class Solution {
    public boolean canPartition(int[] nums) {
        int total = 0;
        for(int num: nums){
            total += num;
        }
        
        if(total % 2 == 0){
            return checkSubsetSumExists(nums, total/2);
        }
        else{
            return false;
        }
    }
    
    public boolean checkSubsetSumExists(int[] arr, int sum){
    	int n = arr.length;

    	boolean[][] dp = new boolean[n+1][sum+1];
    	for(int i=0;i<n+1;i++){
    		for(int j=0;j<sum+1;j++){
    			if(j == 0){
    				dp[i][j] = true;
    			}
    			else if(i == 0 && j != 0){
    				dp[i][j] = false;
    			}
    			else{
    				break;
    			}
    		}
    	}

    	// Fill the dp.
    	for(int i=1;i<n+1;i++){
    		for(int j=1;j<sum+1;j++){
    			if(arr[i - 1] <= j){
    				// Valid element.
    				// We have a choice whether to include this or not.
    				dp[i][j] = dp[i-1][j - arr[i- 1]] || dp[i - 1][j];
    			}
    			else{
    				dp[i][j] = dp[i - 1][j];
    			}
    		}
    	}
    	return dp[n][sum];
    }
}