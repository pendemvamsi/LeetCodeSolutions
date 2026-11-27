class Solution {
    public int minEatingSpeed(int[] piles, int h) {
         int low = 1;
        int high = 0;
 
        for (int pile : piles) {
            if (pile > high) {
                high = pile;
            }
        }
 
        while (low < high) {
            int mid = low + (high - low) / 2;
 
            if (canFinish(piles, h, mid)) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
 
        return low;
    }
 
    private boolean canFinish(int[] piles, int h, int speed) {
        long hoursNeeded = 0;
        for (int pile : piles) {
            hoursNeeded += (pile + (long) speed - 1) / speed;
            if (hoursNeeded > h) return false;
        }
        return hoursNeeded <= h;
    }
        
    
}