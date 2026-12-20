class Solution {
    public char findTheDifference(String s, String t) {
        char[] arr = s.toCharArray();
        char[] arr1 = t.toCharArray();
        char st = 0;
        for(int i = 0;i<arr.length;i++) st = (char)(st^arr[i]);
        for(int i = 0;i<arr1.length;i++) st = (char)(st^arr1[i]);
        return st;
    }
}