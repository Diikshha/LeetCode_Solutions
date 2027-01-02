class Solution {
    public int largestRectangleArea(int[] heights) {
        int n=heights.length;
        Stack<Integer> st = new Stack<>();
        int maxArea=0;
        for(int i=0;i<=n;i++){
            int currHeight=0;
            if(i<n){
                currHeight = heights[i];
            }
            while(!st.isEmpty() && heights[st.peek()]>currHeight){
                int index= st.pop();
                int height = heights[index];
                int right=i;
                int left=-1;
                if(!st.isEmpty()){
                    left = st.peek();
                }
                int width = right-left-1;
                int area = height*width;
                maxArea = Math.max(area, maxArea);
            }
            if(i<n){
                st.push(i);
            }
        }
        return maxArea;
    }
}