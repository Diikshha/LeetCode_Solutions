class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        fun(0,nums, ans, new ArrayList<>());
        return ans;
    }
    private void fun(int ind, int[] nums, List<List<Integer>> ans, List<Integer> ds){
        if(ind==nums.length){
            ans.add(new ArrayList<>(ds));
            return;
        }
        ds.add(nums[ind]);
        fun(ind+1, nums, ans, ds);
        ds.remove(ds.size()-1);
        fun(ind+1, nums, ans, ds);
    }
}