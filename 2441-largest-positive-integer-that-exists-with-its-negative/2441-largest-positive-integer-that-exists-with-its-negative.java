class Solution {
    public int findMaxK(int[] nums) {
        Arrays.sort(nums);
        int i=0, j=nums.length - 1;
        while(i < j){
            int left = -1 * nums[i];
            if(left > nums[j]) i++;
            else if(left < nums[j]) j--;
            else return nums[j];
        }
        return -1;
    }
}