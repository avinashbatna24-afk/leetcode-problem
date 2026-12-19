class Solution {
    public int lengthOfLastWord(String s) {
        int length = 0;
        String st = s.stripTrailing();
        for(int i = st.length()-1;i>=0;i--){
            if(st.charAt(i) == ' ') break;
            length++;
        }
        return length;
    }
}