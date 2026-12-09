class Solution {
    public int maxScore(int[] points, int k) {
        int n=points.length;
        int lsum=0;
        int rsum=0;
        int maxSum=0;
        for(int i=0;i<k;i++){
            lsum=lsum+points[i];
            maxSum=lsum;
        }
        int rindex=n-1;
        for(int i=k-1;i>=0;i--){
            lsum=lsum-points[i];
            rsum=rsum+points[rindex];
            rindex--;
            maxSum = Math.max(maxSum, lsum+rsum);
        }
        return maxSum;
    }
}