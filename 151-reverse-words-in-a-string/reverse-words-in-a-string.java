class Solution {
    public String reverseWords(String s) {
        String[] words = s.trim().split("\\s+");
        String ans = "";
        int i = 0;
        int j = words.length-1;
        while(i<=j){
            String temp = words[i];
            words[i] = words[j];
            words[j] = temp;
            i++;
            j--;
        }
        for(int k = 0;k<words.length;k++){
            ans+=words[k];
            ans+=" ";
        }
        return ans.strip();
    }
}