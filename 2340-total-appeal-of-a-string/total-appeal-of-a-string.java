class Solution{
    public long appealSum(String s){
        int n=s.length();
        long ans=0;
        for(char ch='a';ch<='z';ch++){
            int last=-1;
            for(int i=0;i<n;i++){
                if(s.charAt(i)==ch){
                    ans+=(long)(i-last)*(n-i);
                    last=i;
                }
            }
        }
        return ans;
    }
}