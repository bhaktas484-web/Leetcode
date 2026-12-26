class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> res = new ArrayList<>();
        for(int i:bulbs){
            if(res.indexOf(i)==-1){
                res.add(i);
            }
            else{
                res.remove(res.indexOf(i));
            }
        }
        Collections.sort(res);
        return res;
    }
}