class Solution {
    public static boolean checkKthBit(int n ,int k){
        return ((n>>k) & 1) == 1;
    }
    public int hammingWeight(int n) {
        int count = 0;
        for(int i = 0;i<32;i++){
            if(checkKthBit(n,i)) count++; 
        }
        return count;
    }
}