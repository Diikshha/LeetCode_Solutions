class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        boolean[] used = new boolean[nums.length];
        permu(nums, used, new ArrayList<>(), result);
        return  result;
    }
    private void permu(int[] nums, boolean[] used, List<Integer> ds, List<List<Integer>> result){
        if(ds.size()==nums.length){
            result.add(new ArrayList<>(ds));
            return;
        }
        for(int i=0;i<nums.length;i++){
            if(!used[i]){
                used[i]=true;
                ds.add(nums[i]);
                permu(nums, used, ds, result);
                ds.remove(ds.size()-1);
                used[i]=false;
            }
        }
    }
}