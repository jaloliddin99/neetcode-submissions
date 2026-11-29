
class Solution {
    List<List<Integer>> list = new ArrayList<>();

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);

        dfs(candidates, 0, target, new ArrayList<>());

        return list;
    }

    public void dfs(int[] candidates, int i, int target,
                    List<Integer> sublist) {

        if (target == 0) {
            list.add(new ArrayList<>(sublist));
            return;
        }

        if (target < 0 || i >= candidates.length) {
            return;
        }
        sublist.add(candidates[i]);

        dfs(candidates, i + 1, target - candidates[i], sublist);

        sublist.remove(sublist.size() - 1);

        int next = i + 1;

        while (next < candidates.length &&
               candidates[next] == candidates[i]) {
            next++;
        }

        dfs(candidates, next, target, sublist);
    }
}
