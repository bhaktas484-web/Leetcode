class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> res = new TreeSet<>();
        for (int bulb : bulbs) {
            if (!res.add(bulb)) {
                res.remove(bulb);
            }
        }
        return new ArrayList<>(res);
    }
}
