class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int left = 1; 
        int right = 0;

        for(int num: piles){
            right = Math.max(num, right);
        }

        while(left < right){
            int mid = (left + right) / 2;

            int hours = 0;

            for(int pile: piles){
                hours += pile/mid;

                if(pile % mid != 0){
                    hours++;
                }
            }

            if (hours <= h) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return left;


    }
}