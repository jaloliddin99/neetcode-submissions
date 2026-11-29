class Solution {

    List<List<Integer>> list = new ArrayList<>();
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        dfs(nums, 0, new ArrayList<>());

        return list;
        
    }

    public void dfs(int[] nums, int i, List<Integer> sublist){
        if(i >= nums.length){
            list.add(new ArrayList<>(sublist));
            return;
        }

        sublist.add(nums[i]);

        dfs(nums, i + 1, sublist);

        sublist.remove(sublist.size() - 1);

        int next = i + 1;
        while(next < nums.length && nums[next] == nums[i]){
            next++;
        }

        dfs(nums, next, sublist);
    }
}
