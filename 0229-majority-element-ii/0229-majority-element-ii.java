class Solution {
    public List<Integer> majorityElement(int[] nums) {
        Arrays.sort(nums);
        int count = 1;
        int cand = nums[0];
        List<Integer> res = new ArrayList<>();

        for (int i = 1; i < nums.length; i++) {

            if (nums[i] == cand) {
                count++;
            } else {
                if (count > nums.length / 3) {
                    res.add(cand);
                }

                cand = nums[i];
                count = 1;
            }
        }

        if (count > nums.length / 3) {
            res.add(cand);
        }

        return res;
    }
}