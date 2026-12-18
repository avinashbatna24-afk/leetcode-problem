class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n[] = new int[nums.length];
        n[0] = 1;
        for(int i = 1;i<nums.length;i++){
            n[i] = n[i-1]*nums[i-1];
        }
        int post = 1;
        for(int i = nums.length-2;i>=0;i--){
            post *= nums[i+1];
            n[i] *= post;
        }
        return n;
    }

}