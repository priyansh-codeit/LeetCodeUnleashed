class Solution{
    public int maxPossibleScore(int[] start,int d){
        Arrays.sort(start);
        int n=start.length,ans=0;
        long left=0,right=(long)start[n-1]+d;
        while(left<=right){
            long mid=left+(right-left)/2;
            if(isPossible(start,mid,d)){
                ans=(int)mid;
                left=mid+1;
            }
            else
                right=mid-1;
        }
        return ans;
    }
    public boolean isPossible(int[] arr,long x,long d){
        long prev=arr[0];
        for(int i=1;i<arr.length;i++){
            long min=arr[i];
            long max=arr[i]+d;
            if(prev+x<=max)
                prev=Math.max(prev+x,min);
            else
                return false;
        }
        return true;
    }
}