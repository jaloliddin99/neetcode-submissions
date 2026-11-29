
class Solution {
    List<List<Integer>> result = new ArrayList<>();

    public List<List<Integer>> permute(int[] nums) {
        boolean[] used = new boolean[nums.length];

        dfs(nums, used, new ArrayList<>());

        return result;
    }

    private void dfs(int[] nums, boolean[] used,
                     List<Integer> path) {

        if (path.size() == nums.length) {
            result.add(new ArrayList<>(path));
            return;
        }

        for (int i = 0; i < nums.length; i++) {

            if (used[i]) {
                continue;
            }

        
            path.add(nums[i]);
            used[i] = true;

            dfs(nums, used, path);

            path.remove(path.size() - 1);
            used[i] = false;
        }
    }
}
