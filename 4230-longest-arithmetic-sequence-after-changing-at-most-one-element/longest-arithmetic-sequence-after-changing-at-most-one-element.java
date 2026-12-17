class Solution {
    public int longestArithmetic(int[] a) {
        int n=a.length;
        if(n<=2){
            return n;
        }

        int[] l=new int[n];
        int[] r=new int[n];
        l[0]=1;
        l[1]=2;
        r[n-1]=1;
        r[n-2]=2;

        int ans=2;
        for(int i=2;i<n;i++){
            if(a[i]-a[i-1]==a[i-1]-a[i-2]){
                l[i]=l[i-1]+1;
            }else{
                l[i]=2;
            }
            ans=Math.max(ans,l[i]);
        }

        for(int i=n-3;i>=0;i--){
            if(a[i+1]-a[i]==a[i+2]-a[i+1]){
                r[i]=r[i+1]+1;
            }else{
                r[i]=2;
            }
            ans=Math.max(ans,r[i]);
        }

        for(int i=0;i<n;i++){
            if(i>0){
                ans=Math.max(ans,l[i-1]+1);
            }
            if(i+1<n){
                ans=Math.max(ans,r[i+1]+1);
            }
            if(i>0&&i+1<n&&(a[i+1]-a[i-1])%2==0){
                int d=(a[i+1]-a[i-1])/2;
                int k=3;
                if(i>1&&a[i-1]-a[i-2]==d){
                    k+=l[i-1]-1;
                }
                if(i+2<n&&a[i+2]-a[i+1]==d){
                    k+=r[i+1]-1;
                }
                ans=Math.max(ans,k);
            }
        }

        return ans;
    }
}