class Solution {
    public int secondHighest(String s) {
        int maxi = -1, smaxi = -1;
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            if(ch >= '0' && ch <= '9'){
                if(ch - '0' > maxi){
                    smaxi = maxi;   
                    maxi = ch - '0';
                }else if(smaxi < ch - '0' && maxi > ch - '0'){
                    smaxi = ch - '0';
                }
            }else
                continue;
        }
        return smaxi;
    }
}