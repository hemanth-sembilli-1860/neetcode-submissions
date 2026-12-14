class Solution {
    public char findTheDifference(String s, String t) {
        char c = '\0';
        int n = s.length();
        int m = t.length();
        for (int i = 0;i<n;i++){
            c ^= s.charAt(i);
        }
        for (int i = 0;i<m;i++){
            c ^= t.charAt(i);
        }
        return c;
    }
}