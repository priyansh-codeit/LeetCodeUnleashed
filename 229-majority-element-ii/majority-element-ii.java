class Solution {
    public List<Integer> majorityElement(int[] a) {
        int c1=0,c2=0,k1=0,k2=0;
        for(int x:a){
            if(x==c1)
            k1++;
            else if(x==c2)
            k2++;
            else if(k1==0){
                c1=x;
                k1=1;
                }
            else if(k2==0){
                c2=x;
                k2=1;
                }
            else{
                k1--;
                k2--;}
        }
        k1=0;k2=0;
        for(int x:a){
            if(x==c1)
            k1++;
            else if(x==c2)
            k2++;
        }
        List<Integer> res=new ArrayList<>();
        int n=a.length;
        if(k1>n/3)res.add(c1);
        if(k2>n/3)res.add(c2);
        return res;
    }
}