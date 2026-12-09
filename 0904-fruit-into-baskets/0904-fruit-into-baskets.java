class Solution {
    public int totalFruit(int[] fruits) {
        int left=0;
        int right=0;
        int n=fruits.length;
        int k=2;
        int maxLen=0;
        HashMap<Integer, Integer> map = new HashMap<>();
        while(right<n){
            map.put(fruits[right], map.getOrDefault(fruits[right], 0)+1);
            if(map.size()>k){
                map.put(fruits[left], map.get(fruits[left])-1);
                if(map.get(fruits[left])==0){
                    map.remove(fruits[left]);
                }
                left++;
            }
            if(map.size()<=k){
                maxLen = Math.max(maxLen, right-left+1);
            }
            right++;
        }
        return maxLen;
    }
}