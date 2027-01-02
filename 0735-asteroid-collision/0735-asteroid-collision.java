class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> st = new Stack<>();
        for(int current  : asteroids){
            boolean destroyed=false;
            while(!st.isEmpty() && st.peek()>0 && current<0){
                if(st.peek() < -current){
                    st.pop();
                    continue;
                }
                else if(st.peek() == -current){
                    st.pop();
                }
                destroyed=true;
                break;
            }
            if(!destroyed){
                st.push(current);
            }
        }
        int[] ans = new int[st.size()];
        for(int i=0;i<ans.length;i++){
            ans[i]=st.get(i);
        }
        return ans;
    }
}