class Solution {
    public int distributeCandies(int[] candyType) {
        Set<Integer> ans = new HashSet<>();
        for (int candy : candyType) {
            ans.add(candy);
        }
        return Math.min(ans.size(), candyType.length / 2);
    }
}
