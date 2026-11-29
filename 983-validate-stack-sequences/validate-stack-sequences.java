class Solution {
    public boolean validateStackSequences(int[] pushed, int[] popped) {
        int [] arr= new int [pushed.length];
        int p1=0,j=0;
        for(int i=0;i<pushed.length;i++){
          arr[p1]=pushed[i];
          p1++;
          while(p1!=0&&popped[j]==arr[p1-1]){
                j++;
                p1--;
          }
        }
        if(p1==0)
        return true;
        else return false;
    }
}