class Solution {
    public int longestSubstring(String s, int k) {
        int cnt = 0;
        int n = s.length();

        for(int i=0; i<n; i++){
            var mpp = new HashMap<Character, Integer>();
            for(int j=i; j<n; j++){
                char ch = s.charAt(j);
                mpp.put(ch, mpp.getOrDefault(ch, 0) + 1);
                boolean flag = true;
                for(var it : mpp.entrySet()){
                    if(it.getValue() < k){
                        flag = false;
                        break;
                    }
                }
                if(flag){
                    cnt = Math.max(cnt, j-i+1);
                }
            }
        }
        return cnt;
    }
}