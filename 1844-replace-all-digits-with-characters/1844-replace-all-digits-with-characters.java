class Solution {
    public String replaceDigits(String s) {
        char[] vals = s.toCharArray();
        int n = s.length();
        for(int i=1; i<n; i+=2){
            vals[i] = (char) (vals[i - 1] + (vals[i] - '0'));
        }
        return new String(vals);
    }
}