class Solution {
    public int minDeletion(String s,int k) {
        int[] freq=new int[26];
        int distinct=0,ans=0;
        for(int i=0;i<s.length();i++){
            freq[s.charAt(i)-'a']++;
        }
        for(int i=0;i<26;i++){
            if(freq[i]>0)
                distinct++;
        }
        while(distinct>k){
            int min=Integer.MAX_VALUE;
            int idx=-1;
            for(int i=0;i<26;i++){
                if(freq[i]>0&&freq[i]<min){
                    min=freq[i];
                    idx=i;
                }
            }
            ans+=min;
            freq[idx]=0;
            distinct--;
        }
        return ans;
    }
}
