class Solution {
    public long maxProduct(int[] nums) {
        
        int nagative = 0, n = nums.length;
        for(int i=0; i<n; i++){
            if(nums[i] < 0){
                nums[i] = nums[i] * -1;
            }
        }
        Arrays.sort(nums);
        long sum =(long)nums[n-1] * nums[n-2] * 100000L;
        return sum;
    }
}