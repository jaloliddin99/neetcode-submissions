class Solution {
    public int singleNumber(int[] nums) {
        if(nums.length == 1) return nums[0];
        int number = 0;
        for (int num : nums) {
            number ^= num;
        }
        return number;
    }
}