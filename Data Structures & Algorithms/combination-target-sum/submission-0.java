class Solution {
    List<List<Integer>> list = new ArrayList<>();

    public List<List<Integer>> combinationSum(int[] nums, int target) {
        
        dfs(nums, 0, target, new ArrayList<>());

        return list;
    }

    public void dfs(int[] nums, int i, int target, List<Integer> sublist){
        if(target == 0){
            list.add(new ArrayList<>(sublist));
            return;
        }

        if(target < 0 || i >= nums.length){
            return;
        }

        sublist.add(nums[i]);

        dfs(nums, i, target - nums[i], sublist);

        sublist.remove(sublist.size() - 1);

        dfs(nums, i + 1, target, sublist);
    }
}
