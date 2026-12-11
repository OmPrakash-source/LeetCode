class Solution {
    public int findMaxK(int[] nums) {

//------------------ Approach 1 ----------------------

        // Arrays.sort(nums);
        // int i=0, j=nums.length - 1;
        // while(i < j){
        //     int left = -1 * nums[i];
        //     if(left > nums[j]) i++;
        //     else if(left < nums[j]) j--;
        //     else return nums[j];
        // }
        // return -1;

//------------------ Approach 2 ----------------------
        HashSet<Integer>st = new HashSet<>();
        int ans = -1;
        for(int i=0; i<nums.length; i++){
            int val = -1 * nums[i];
            if(st.contains(val)){
                ans = Math.max(ans, Math.max(val, nums[i]));
            }
            st.add(nums[i]);
        }
        return ans;
    }
}