class Solution {
    public List<Integer> largestDivisibleSubset(int[] nums) {

        int n = nums.length;

        Arrays.sort(nums);

        int[] dp = new int[n];
        int[] hash = new int[n];

        Arrays.fill(dp, 1);

        for (int i = 0; i < n; i++) {
            hash[i] = i;

            for (int j = 0; j < i; j++) {

                if (nums[i] % nums[j] == 0 &&
                    dp[j] + 1 > dp[i]) {

                    dp[i] = dp[j] + 1;
                    hash[i] = j;
                }
            }
        }

        int max = 0;
        int lastIndex = 0;

        for (int i = 0; i < n; i++) {
            if (dp[i] > max) {
                max = dp[i];
                lastIndex = i;
            }
        }

        List<Integer> ans = new ArrayList<>();

        while (hash[lastIndex] != lastIndex) {
            ans.add(nums[lastIndex]);
            lastIndex = hash[lastIndex];
        }

        ans.add(nums[lastIndex]);

        Collections.reverse(ans);

        return ans;
    }
}