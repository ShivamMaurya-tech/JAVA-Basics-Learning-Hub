class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n = nums.length; // You forgot to declare 'n'
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                if(i == j) {
                    continue;
                }
                if(nums[i] + nums[j] == target) {
                    return new int[] {i, j}; // Use 'new int[] {i, j}' instead of [i,j]
                }
            }
        }
        return new int[0]; // In case no pair is found
    }
}

        
    
LEETCODE CODE HERE
