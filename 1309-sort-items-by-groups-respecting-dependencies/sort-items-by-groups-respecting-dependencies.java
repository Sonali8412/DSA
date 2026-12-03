import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int nextGroupId = m;
        int[] itemGroup = new int[n];
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                itemGroup[i] = nextGroupId++;
            } else {
                itemGroup[i] = group[i];
            }
        }

        int totalGroups = nextGroupId;

        // Item graph
        List<List<Integer>> itemGraph = new ArrayList<>(n);
        int[] itemInDegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        // Group graph (avoid duplicate edges between the same pair of groups)
        List<Set<Integer>> groupGraph = new ArrayList<>(totalGroups);
        int[] groupInDegree = new int[totalGroups];
        for (int g = 0; g < totalGroups; g++) {
            groupGraph.add(new HashSet<>());
        }

        for (int curr = 0; curr < n; curr++) {
            int currGrp = itemGroup[curr];
            for (int prev : beforeItems.get(curr)) {
                itemGraph.get(prev).add(curr);
                itemInDegree[curr]++;

                int prevGrp = itemGroup[prev];
                if (prevGrp != currGrp && groupGraph.get(prevGrp).add(currGrp)) {
                    groupInDegree[currGrp]++;
                }
            }
        }

        List<Integer> sortedItems = topoSort(n, itemGraph, itemInDegree);
        if (sortedItems.size() < n) {
            return new int[0]; // Cycle in item dependencies
        }

        List<List<Integer>> groupAdjList = new ArrayList<>(totalGroups);
        for (int g = 0; g < totalGroups; g++) {
            groupAdjList.add(new ArrayList<>(groupGraph.get(g)));
        }

        List<Integer> sortedGroups = topoSort(totalGroups, groupAdjList, groupInDegree);
        if (sortedGroups.size() < totalGroups) {
            return new int[0]; // Cycle in group dependencies
        }

        // Bucket sorted items by their group
        Map<Integer, List<Integer>> groupedItems = new HashMap<>();
        for (int item : sortedItems) {
            groupedItems.computeIfAbsent(itemGroup[item], k -> new ArrayList<>()).add(item);
        }

        // Combine items following the sorted group order
        int[] result = new int[n];
        int idx = 0;
        for (int grp : sortedGroups) {
            List<Integer> itemsInGrp = groupedItems.get(grp);
            if (itemsInGrp != null) {
                for (int item : itemsInGrp) {
                    result[idx++] = item;
                }
            }
        }

        return result;
    }

    private List<Integer> topoSort(int nodes, List<List<Integer>> adj, int[] inDegree) {
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < nodes; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>(nodes);
        while (!queue.isEmpty()) {
            int u = queue.poll();
            order.add(u);
            for (int v : adj.get(u)) {
                inDegree[v]--;
                if (inDegree[v] == 0) {
                    queue.offer(v);
                }
            }
        }

        return order;
    }
}