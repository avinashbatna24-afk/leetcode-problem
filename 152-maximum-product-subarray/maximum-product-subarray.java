class Solution {
    public int maxProduct(int[] nums) {
        int max = Integer.MIN_VALUE;
        int prefix = 1;
        int suffix = 1;
        boolean found = false;
        for(int i = 0;i<nums.length;i++){
            if(prefix == 0){
                prefix =1;
                found = true;
            }
            if(suffix == 0){
                suffix =1;
                found = true;
            }
            prefix = prefix * nums[i];
            suffix = suffix *nums[nums.length-i-1];
            max = Math.max(max,Math.max(prefix,suffix));
        }
        if(max<0 && found) max = 0;
        return max;
    }
}