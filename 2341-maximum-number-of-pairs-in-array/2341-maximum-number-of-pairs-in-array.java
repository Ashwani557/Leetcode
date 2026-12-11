class Solution {
    public int[] numberOfPairs(int[] nums) {
        Arrays.sort(nums);

        int[] res = new int[2];
        int count = 0;
        int uni = 0;

        for (int i = 1; i < nums.length; i++) {
            if (nums[i - 1] == nums[i]) {
                count++;
                i++;
            }
        }

        uni = nums.length - 2 * count;

        res[0] = count;
        res[1] = uni;

        return res;
    }
}