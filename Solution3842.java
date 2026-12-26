class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        long lo = 0, hi = 0;
        for (int b : bulbs) {
            if (b <= 64) lo ^= 1L << (b - 1);
            else         hi ^= 1L << (b - 65);
        }

        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < 64; i++)
            if ((lo >>> i & 1) == 1) ans.add(i + 1);
        for (int i = 0; i < 36; i++)
            if ((hi >>> i & 1) == 1) ans.add(i + 65);

        return ans;
    }
}
