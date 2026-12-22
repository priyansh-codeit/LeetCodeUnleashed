class Solution {
    public int minDeletion(String s,int k) {
        int a[]=new int[26];
        int cnt=0,ans=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(a[ch-'a']==0)
                cnt++;
            a[ch-'a']++;
        }
        if(cnt<=k)
            return 0;
        Arrays.sort(a);
        for(int i=26-cnt;i<26-k;i++)
            ans+=a[i];
        return ans;
    }
}