class Solution {
    public List<List<Integer>> combinationSum2(int[] nums, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> ds = new ArrayList<>();
        Arrays.sort(nums);
        combination(0, nums, target, ans, ds);
        return ans;
    }
    private void combination(int index, int[] nums, int target,List<List<Integer>> ans,  List<Integer> ds ){
        if(target==0){
            ans.add(new ArrayList<>(ds));
            return;
        }
        for(int i=index;i<nums.length;i++){
            if(i>index && nums[i]==nums[i-1]){
                continue;
            }
            if(nums[i]>target){
                break;
            }
            ds.add(nums[i]);
            combination(i+1, nums, target-nums[i], ans, ds);
            ds.remove(ds.size()-1);
        }
    }
}