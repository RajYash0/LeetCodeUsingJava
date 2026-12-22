class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for (char ch : s.toCharArray()) freq[ch - 'a']++;

        List<Integer> letters = new ArrayList<>();
        for (int f : freq)
            if (f > 0) letters.add(f);

        int d = letters.size(), total = s.length(), best = total;

        for (int mask = 0; mask < (1 << d); mask++) {
            if (Integer.bitCount(mask) > k) continue;
            int kept = 0;
            for (int i = 0; i < d; i++)
                if ((mask >> i & 1) == 1) kept += letters.get(i);
            best = Math.min(best, total - kept);
        }

        return best;
    }
}
