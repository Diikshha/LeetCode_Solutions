class Solution {
    public int[] sortArray(int[] nums) {
        merge(nums, 0, nums.length-1);
        return nums;
    }
    private void merge(int[] nums, int low, int high){
        if(low>=high){
            return;
        }
        int mid = low+(high-low)/2;
        merge(nums, low, mid);
        merge(nums, mid+1, high);
        mergeSort(nums, low, mid, high);
    }
    private void mergeSort(int[] nums, int low, int mid, int high){
        int left=low;
        int right=mid+1;
        ArrayList<Integer> temp = new ArrayList<>();
        while(left<=mid && right<=high){
            if(nums[left]<=nums[right]){
                temp.add(nums[left]);
                left++;
            }
            else{
                temp.add(nums[right]);
                right++;
            }
        }
        while(left<=mid){
            temp.add(nums[left]);
            left++;
        }
        while(right<=high){
            temp.add(nums[right]);
            right++;
        }
        for(int i=low;i<=high;i++){
            nums[i]=temp.get(i-low);
        }
    }
}