class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer>pq = new PriorityQueue<>();
        int j=0, n=nums.length;
        while(j < n){
            pq.add(nums[j]);
            while(pq.size() > k)
                pq.poll();
            j++;
        }
        return pq.peek();
    }
}