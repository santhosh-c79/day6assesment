import java.util.*;
class Solution {
    public int minimumIncompatibility(int[] nums, int k) {
        int n = nums.length;
        int size = n / k;
        Map<Integer, Integer> subsetCost = new HashMap<>();
        for (int mask = 0; mask < (1 << n); mask++) {
            if (Integer.bitCount(mask) != size) continue;
            Set<Integer> set = new HashSet<>();
            int min = Integer.MAX_VALUE;
            int max = Integer.MIN_VALUE;
            boolean valid = true;
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    if (!set.add(nums[i])) {
                        valid = false;
                        break;
                    }
                    min = Math.min(min, nums[i]);
                    max = Math.max(max, nums[i]);
                }
            }
            if (valid) {
                subsetCost.put(mask, max - min);
            }
        }
        int N = 1 << n;
        int[] dp = new int[N];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;
        for (int mask = 0; mask < N; mask++) {
            if (dp[mask] == Integer.MAX_VALUE) continue;

            int remain = ((1 << n) - 1) ^ mask;
            if (remain == 0) continue;
            int first = Integer.numberOfTrailingZeros(remain);
            for (int sub : subsetCost.keySet()) {
                if ((sub & (1 << first)) == 0) continue;
                if ((mask & sub) != 0) continue;
                dp[mask | sub] =
                    Math.min(dp[mask | sub],
                             dp[mask] + subsetCost.get(sub));
            }
        }
        return dp[N - 1] == Integer.MAX_VALUE ? -1 : dp[N - 1];
    }
}