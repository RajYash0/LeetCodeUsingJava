class Solution {
    public List<Integer> sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        for (int i = 0; i < n; i++)
            if (group[i] < 0)
                group[i] = m + i;  // an item without a group is its own group
        List<List<Integer>> beforeGroups = new ArrayList<>();  // the groups that must come before each group
        for (int g = 0; g < m + n; g++)
            beforeGroups.add(new ArrayList<>());
        for (int i = 0; i < n; i++)
            for (int j : beforeItems.get(i))
                if (group[j] != group[i])
                    beforeGroups.get(group[i]).add(group[j]);

        List<Integer> items = toposort(beforeItems), groups = toposort(beforeGroups);
        if (items.isEmpty() || groups.isEmpty())
            return List.of();
        int[] rank = new int[m + n];
        for (int r = 0; r < m + n; r++)
            rank[groups.get(r)] = r;
        items.sort(Comparator.comparingInt(i -> rank[group[i]]));  // stable: the items of a group keep their order
        return items;
    }

    private List<Integer> toposort(List<List<Integer>> before) {  // before.get(v): everything that must come before v
        int n = before.size();
        List<List<Integer>> after = new ArrayList<>();  // after.get(u): everything that waits for u
        for (int v = 0; v < n; v++)
            after.add(new ArrayList<>());
        int[] need = new int[n];  // need[v]: how many v still waits for
        List<Integer> ready = new ArrayList<>();
        for (int v = 0; v < n; v++) {
            need[v] = before.get(v).size();
            for (int u : before.get(v))
                after.get(u).add(v);
            if (need[v] == 0)
                ready.add(v);
        }
        for (int k = 0; k < ready.size(); k++)  // the list grows while we walk it
            for (int v : after.get(ready.get(k)))
                if (--need[v] == 0)
                    ready.add(v);
        return ready.size() == n ? ready : List.of();  // a cycle leaves somebody waiting
    }
}
