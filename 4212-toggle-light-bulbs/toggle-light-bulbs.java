class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] on=new boolean[101];
        List<Integer> res=new ArrayList<>();
        for(int b:bulbs){
            on[b]=!on[b];
        }
        for(int i=0;i<=100;i++){
            if(on[i])
            res.add(i);
        }
        return res;
    }
}