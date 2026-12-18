class Solution {
    public int dominantIndex(int[] nums) {
        int max = 0;
        int ind = -1;
        for(int i = 0;i<nums.length;i++){
            max = Math.max(max,nums[i]);
        }
        boolean result = true;
        for(int i = 0;i<nums.length;i++){
            if(max == nums[i]) {
                ind = i;
                break;
            }
        }
        for(int i = 0;i<nums.length;i++){
            if(nums[i] == max) continue;
            if(max < nums[i]*2) {
                result = false;
                break;
            } 
        }
        if(result) return ind;
        return -1;

    }
}