class Solution {
    public long appealSum(String s) {

        int n = s.length();
        long result = 0;
        
//-------------------------- Approach 1 ----------------------------- By ME
        // for(int i=0; i<n; i++){
        //     var mpp = new HashMap<Character, Integer>();
        //     for(int j=i; j<n; j++){
        //         char ch = s.charAt(j);
        //         mpp.put(ch, mpp.getOrDefault(ch, 0) + 1);
        //         result += mpp.size();
        //     }
        // }
        // return result;

//-------------------------- Approach 2 ----------------------------- By AI
        long current = 0;
        int[] last = new int[128];
        Arrays.fill(last, -1);

        for (int i=0; i<n; i++){
            char ch = s.charAt(i);
            current += i - last[ch];
            last[ch] = i;
            result += current;
        }
        return result;
    }
}