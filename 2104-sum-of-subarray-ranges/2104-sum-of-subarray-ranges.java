class Solution {
    public long subArrayRanges(int[] nums) {
        long sum = 0, n=nums.length;
        for(int i=0; i<n; i++){
            int maxi = Integer.MIN_VALUE;
            int mini = Integer.MAX_VALUE;
            for(int j=i; j<n; j++){
                if(mini > nums[j])
                    mini = nums[j];
                if(maxi < nums[j])
                    maxi = nums[j];
                sum += (maxi - mini);
            }
        }
        return sum;
    }
}