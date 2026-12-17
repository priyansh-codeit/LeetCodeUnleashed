class Solution {
    public int maxProduct(int n) {
        int fm=Integer.MIN_VALUE;
        int sm=Integer.MIN_VALUE;
           while(n > 0){
            int d=n%10;
            if(d>fm){
                sm=fm;
                fm=d;
            }
            else if(d>sm)
            sm=d;
            n=n/10;
           }
           return fm*sm;
    }
}