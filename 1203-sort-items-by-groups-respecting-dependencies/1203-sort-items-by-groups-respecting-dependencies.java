import java.util.*;
class Solution {
    public int[] sortItems(int n, int m, int[] group,List<List<Integer>> beforeItems) {
        int groupCount = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = groupCount;
                groupCount++;
            }
        }
        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }
        for (int i = 0; i < groupCount; i++) {
            groupGraph.add(new ArrayList<>());
        }
        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[groupCount];
        for (int i = 0; i < n; i++) {
            for (int before : beforeItems.get(i)) {
                itemGraph.get(before).add(i);
                itemIndegree[i]++;
                if (group[before] != group[i]) {
                    groupGraph.get(group[before]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }
        List<Integer> sortedGroups =
            topologicalSort(groupGraph, groupIndegree, groupCount);
        if (sortedGroups.size() != groupCount) {
            return new int[0];
        }
        List<Integer> sortedItems =
            topologicalSort(itemGraph, itemIndegree, n);
        if (sortedItems.size() != n) {
            return new int[0];
        }
        List<List<Integer>> groupedItems = new ArrayList<>();

        for (int i = 0; i < groupCount; i++) {
            groupedItems.add(new ArrayList<>());
        }
        for (int item : sortedItems) {
            groupedItems.get(group[item]).add(item);
        }
        int[] answer = new int[n];
        int index = 0;
        for (int g : sortedGroups) {
            for (int item : groupedItems.get(g)) {
                answer[index] = item;
                index++;
            }
        }
        return answer;
    }
    public List<Integer> topologicalSort(
        List<List<Integer>> graph,
        int[] indegree,
        int size) {
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }
        List<Integer> result = new ArrayList<>();
        while (!queue.isEmpty()) {
            int current = queue.poll();
            result.add(current);
            for (int next : graph.get(current)) {
                indegree[next]--;
                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }
        return result;
    }
}