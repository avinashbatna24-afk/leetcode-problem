class Solution {
    public static boolean checkKthBit(int n,int k){
        return ((n>>k) & 1) == 1;
    }
    public int[] countBits(int n) {
        int a[] = new int[n+1];
        for(int i = 0;i<=n;i++){
            int count = 0;
            for(int j = 0;j<32;j++){
                if(checkKthBit(i,j)) count++;
            }
            a[i] = count;
        }
        return a;
    }
}