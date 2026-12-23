class Solution {
    public int missingNumber(int[] nums) {
        // T.C = O(N), S.C = O(1);
        int n = nums.length;
        int sum = (n*(n+1))/2;
        int sum2 = 0;
        for(int i=0;i<n;i++)
        {
            sum2 += nums[i];
        }

        return sum-sum2;
    }
}

// https://leetcode.com/problems/missing-number/solutions/4754401/beats-98-users-4-approaches-cjavapythonj-bz73
// understood the approach from his explanation.
