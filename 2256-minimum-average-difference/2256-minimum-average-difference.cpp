class Solution {
public:
    int minimumAverageDifference(vector<int>& nums) {
        int n = nums.size();

        vector<long long> sufix(n + 1, 0);

        int idx = 0;
        long long mini = LLONG_MAX;

        for (int i = n - 1; i >= 0; i--) {
            sufix[i] = sufix[i + 1] + nums[i];
        }

        long long sum = 0;

        for (int i = 0; i < n; i++) {
            sum += nums[i];

            long long leftDiff = sum / (i + 1);
            long long rightDiff = 0;

            if (n - i - 1 != 0) {
                rightDiff = sufix[i + 1] / (n - i - 1);
            }

            long long diff = abs(leftDiff - rightDiff);

            if (mini > diff) {
                mini = diff;
                idx = i;
            }
        }

        return idx;
    }
};