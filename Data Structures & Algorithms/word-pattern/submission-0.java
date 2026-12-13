class Solution {
    public boolean wordPattern(String pattern, String s) {
        HashMap<Character,String> map = new HashMap<>();
        int n = pattern.length();
        String arr[] = s.split(" ");
        int m = arr.length;
        if (n!=m){
            return false;
        }
        for (int i = 0;i<n;i++){
            char c = pattern.charAt(i);
            if (map.containsKey(c)) {
                if (!arr[i].equals(map.get(c))) {
                    return false;
                }
            }
            else {
                if (map.containsValue(arr[i])){
                    return false;
                }
                else {
                    map.put(c,arr[i]);
                }
            }
        }
        return true;
    }
}