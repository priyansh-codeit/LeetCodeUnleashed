class Solution{
    public long appealSum(String s){
        int a[]=new int[26];
        long ans=0,cnt=0;
        for(int i=0;i<s.length();i++){
            int idx=s.charAt(i)-'a';
            cnt+=i+1-a[idx];
            a[idx]=i+1;
            ans+=cnt;
        }
        return ans;
    }
}