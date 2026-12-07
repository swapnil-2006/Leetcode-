class Solution {
    public int[] smallestTrimmedNumbers(String[] nums, int[][] queries) {
            int n = nums.length;
        int[] ans = new int[queries.length];

        for (int q = 0; q < queries.length; q++) {
            int k = queries[q][0];
            int trim = queries[q][1];

            Integer[] indices = new Integer[n];

            for (int i = 0; i < n; i++) {
                indices[i] = i;
            }

            Arrays.sort(indices, (a, b) -> {
                String s1 = nums[a].substring(nums[a].length() - trim);
                String s2 = nums[b].substring(nums[b].length() - trim);

                int cmp = s1.compareTo(s2);

                if (cmp == 0) {
                    return a - b;
                }

                return cmp;
            });

            ans[q] = indices[k - 1];
        }

        return ans;

    }
}