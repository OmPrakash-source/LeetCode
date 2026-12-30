class Solution {
    public String kthDistinct(String[] arr, int k) {
        var mpp = new HashMap<String, Integer>();

        for(var s : arr)
            mpp.put(s, mpp.getOrDefault(s, 0) + 1);
        
        for(var s : arr){
            if(mpp.containsKey(s) && mpp.get(s) == 1){
                // System.out.println(s + " " + mpp.get(s) + " " + mpp.containsKey(s));
                if(k == 1) return s;
                k--;
            }
        }
        return "";
    }
} 