class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer,Integer> mpp=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            mpp.put(nums[i],i);

        }
         for (int[] it:operations) {
            int ov=it[0];
            int nv=it[1];
            int idx=mpp.get(ov);
            mpp.remove(ov);
            mpp.put(nv,idx);
             nums[idx]=nv;
         }
         return nums;
    }
}