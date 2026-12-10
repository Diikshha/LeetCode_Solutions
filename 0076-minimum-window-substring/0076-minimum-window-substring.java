class Solution {
    public String minWindow(String s, String t) {
        int n=s.length();
        int m=t.length();
        if(n<m){
            return "";
        }
        int[] hash = new int[128];
        for(int i=0;i<m;i++){
            hash[t.charAt(i)]++;
        }
        int left=0;
        int right=0;
        int minLen = Integer.MAX_VALUE;
        int startIndex=-1;
        int count=m;
        while(right<n){
            char ch = s.charAt(right);
            if(hash[ch]>0){
                count--;
            }
            hash[ch]--;
            while(count==0){
                int len=right-left+1;
                if(len<minLen){
                    minLen=len;
                    startIndex=left;
                }
                char leftChar = s.charAt(left);
                hash[leftChar]++;
                if(hash[leftChar]>0){
                    count++;
                }
                left++;
            }
            right++;
        }
        if(startIndex==-1){
            return "";
        }
        return s.substring(startIndex, startIndex+minLen);
    }
}