class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        var list = new ArrayList<Integer>();

        // var mpp = new HashMap<Integer, Integer>();
        // for(int i : bulbs){
        //     mpp.put(i, mpp.getOrDefault(i, 0) + 1);
        // }
        // for(var it : mpp.entrySet()){
        //     if(it.getValue() % 2 != 0){
        //         list.add(it.getKey());
        //     }
        // }
        // Collections.sort(list);
        // return list;

        boolean []isHave = new boolean[101];
        for(int bulb : bulbs){
            isHave[bulb] = !isHave[bulb];
        }
        for(int i=1; i<=100; i++){
            if(isHave[i]){
                list.add(i);
            }
        }
        return list;
    }
}