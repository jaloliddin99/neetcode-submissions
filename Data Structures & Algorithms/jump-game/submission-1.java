public class Solution {
    public boolean canJump(int[] nums) {
        int left = 0;
        int right = 0;


        while(right < nums.length - 1){
            int current = nums[left];
            int maxReach = 0;
            for(int i = left; i <= right; i++){
                maxReach = Math.max(maxReach, nums[i]+ i);
            }
            if(maxReach <= right){
                return false;
            }

            left = right+1;
            right = maxReach;
        }

        return true;
    }
}
