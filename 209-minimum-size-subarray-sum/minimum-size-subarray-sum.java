class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int n = nums.length;
        int sum = 0;
        int i=0;
        int minLength = Integer.MAX_VALUE;

        for(int j=0; j<n; j++){
            sum = sum + nums[j];
        
        while(sum>=target){
            minLength = Math.min(minLength,j-i+1);
            sum = sum-nums[i];
            i++;
        }
    }
    return minLength == Integer.MAX_VALUE ? 0 : minLength;
}
}