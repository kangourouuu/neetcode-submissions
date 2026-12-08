class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> hasDuplicated = new HashSet<>();

        for (int i = 0; i < nums.length; i++) {
            if (!hasDuplicated.add(nums[i])) {
                return true;
            }
        }
        return false;
    }
}