class Solution {
    public int findNumbers(int[] n) {
        int count = 0;
        for(int i = 0;i<n.length;i++){
           int c = 0;
           while(n[i]!=0) {
            c++;
            n[i]= n[i]/10;
           } 
           if(c%2 == 0) count++;
        }
        return count;
    }
}