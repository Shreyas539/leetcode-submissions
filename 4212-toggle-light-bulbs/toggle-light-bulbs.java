class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] count = new int[101];

        for (int b : bulbs) {
            count[b]++;
        }

        List<Integer> ans = new ArrayList<>();
        for (int b = 1; b <= 100; b++) {
            if (count[b] % 2 == 1) {
                ans.add(b);
            }
        }

        return ans;
    }
}