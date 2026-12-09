class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> ds= new ArrayList<>();
        combination(1, ans, ds, n ,k);
        return ans;
    }
    private void combination(int start, List<List<Integer>> ans, List<Integer> ds, int n, int k){
        if(ds.size()==k){
            ans.add(new ArrayList<>(ds));
            return;
        }
        for(int i=start;i<=n;i++){
            ds.add(i);
            combination(i+1, ans, ds, n, k);
            ds.remove(ds.size()-1);
        }
    }
}