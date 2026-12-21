class Solution {
    public boolean isPerfectSquare(int n) {
        int l = 1;
        int h = n;
        while(l<=h){
            int mid = l+(h-l)/2;
            long sq = (long)mid*mid;
            if(sq == n) return true;
            else if(sq<n) l = mid+1;
            else h = mid-1;
        }
        return false;
    }
}