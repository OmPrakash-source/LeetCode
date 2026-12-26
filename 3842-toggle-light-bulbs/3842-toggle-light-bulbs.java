class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        var mpp = new HashMap<Integer, Integer>();

        for(int i : bulbs){
            mpp.put(i, mpp.getOrDefault(i, 0) + 1);
        }
        var list = new ArrayList<Integer>();
        for(var it : mpp.entrySet()){
            if(it.getValue() % 2 != 0){
                list.add(it.getKey());
            }
        }
        Collections.sort(list);
        return list;
    }
}