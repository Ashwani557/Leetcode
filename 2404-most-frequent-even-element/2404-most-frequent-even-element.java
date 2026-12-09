class Solution {
    public int mostFrequentEven(int[] nums) {
        Arrays.sort(nums);

        int count = 0;
        int maxCount = 0;
        int res = -1;
        int cand = -1;

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] % 2 != 0) {
                continue;
            }

            if (nums[i] == cand) {
                count++;
            } else {
                cand = nums[i];
                count = 1;
            }

            if (count > maxCount) {
                maxCount = count;
                res = cand;
            }
        }

        return res;
    }
}