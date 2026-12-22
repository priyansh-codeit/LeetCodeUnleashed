class Solution {
    public int minDeletion(String s,int k) {
        int[] freq=new int[26];
        int distinct=0,ans=0;
        for(int i=0;i<s.length();i++)
            freq[s.charAt(i)-'a']++;
        for(int x:freq){
            if(x>0)
                distinct++;
        }
        Arrays.sort(freq);
        for(int x:freq){
            if(distinct<=k)
                break;
            if(x>0){
                ans+=x;
                distinct--;
            }
        }
        return ans;
    }
}