class Solution {
    public String convert(String s, int nr) {
        if(nr == 1) return s;
        
        var st = new ArrayList<StringBuilder>();
        for(int i=0; i<nr; i++){
            st.add(new StringBuilder());
        }
        int row = 0, dir = 1;
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            st.get(row).append(ch);
            if(row == 0) dir = 1;
            else if(row == nr-1) dir = -1;
            row+=dir;
        }

        StringBuilder sb = new StringBuilder();
        for(int i=0; i<st.size(); i++){
            sb.append(st.get(i));
        }
        return sb.toString();
    }
}