class Solution {
    public long maxProduct(int[] nums) {
        
        int n = nums.length;

//------------------------------- Approach 1 -------------------------------
        // for(int i=0; i<n; i++){
        //     if(nums[i] < 0){
        //         nums[i] = nums[i] * -1;
        //     }
        // }
        // Arrays.sort(nums);
        // long sum =(long)nums[n-1] * nums[n-2] * 100000L;
        // return sum;

//------------------------------- Approach 2 -------------------------------
        int maxi = Integer.MIN_VALUE;
        int smaxi = Integer.MIN_VALUE;
        for(int i=0; i<n; i++){
            int val = Math.abs(nums[i]);

            if(val > maxi){
                smaxi = maxi;
                maxi = val;
            }else if(val > smaxi){
                smaxi = val;
            }
        }
        return (long) maxi * smaxi * 100000L;


    }
}