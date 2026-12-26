class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int ans=0;
        for(int i=0;i<word.length();i++){
            char ch=word.charAt(i);
            int idx=chars.indexOf(ch);
            if(idx>=0&&limits[idx]>0){
                limits[idx]--;
                ans++;
            }
        }
        return ans;
    }
}