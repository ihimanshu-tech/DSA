class Solution {
public:
    long long maxProduct(vector<int>& nums) {
        int n = nums.size();
        sort(nums.begin(),nums.end());
        long long first = max(abs(nums[0]),abs(nums[n-1]));
        long long second = max(
            max(abs(nums[1]), abs(nums[n-2])),
            min(abs(nums[0]), abs(nums[n-1]))
        );
        return first*second*10e4;
    }
};