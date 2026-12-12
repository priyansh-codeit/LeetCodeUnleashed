class Solution {
    public boolean rotateString(String s,String goal) {
        char[] sa=s.toCharArray();
        char[] gs=goal.toCharArray();
        int n=sa.length;

        if(sa.length!=gs.length){
            return false;
        }
        for(int i=0;i<n;i++){
            if(sa[i]!=gs[0]){
                continue;
            }
            boolean isValid=true;
            for(int j=0;j<n;j++){
                if(sa[(i+j)%n]!=gs[j]){
                    isValid=false;
                    break;
                }
            }
            if(isValid){
                return true;
            }
        }

        return false;
    }
}