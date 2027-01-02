class Solution {
public:
    int minOperations(vector<int>& nums) {
        stack<int>st;
        int cnt = 0;

        for(int i=0; i<nums.size(); i++){
            if(nums[i] == 0) {
                cnt += st.size();
                while(!st.empty()) st.pop();
                continue;
            }

            if(st.empty()) st.push(nums[i]);
            else{
                while(!st.empty() && st.top() > nums[i]){
                    cnt++;
                    st.pop();
                }
                if(!st.empty() && st.top() == nums[i]) continue;
                st.push(nums[i]);
            }
        }
        return cnt + st.size();
    }
};