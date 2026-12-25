class Solution {
    public int flipLights(int n,int presses){
        int seen=0;
        n=Math.min(n,3);
        for(int i=0;i<16;i++){
            int cnt=Integer.bitCount(i);
            if(cnt>presses||(presses-cnt)%2!=0)
                continue;
            int state=0;
            for(int j=1;j<=n;j++){
                int bulb=1;
                if((i&1)!=0)
                    bulb^=1;
                if((i&2)!=0&&j%2==0)
                    bulb^=1;
                if((i&4)!=0&&j%2==1)
                    bulb^=1;
                if((i&8)!=0&&j%3==1)
                    bulb^=1;
                state|=bulb<<(j-1);
            }
            seen|=1<<state;
        }
        return Integer.bitCount(seen);
    }
}