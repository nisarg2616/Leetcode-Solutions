class Solution {
    public int rob(int[] nums) {
        // if(nums.length==2) return Math.max(nums[0],nums[1]);
        // int c=0;
        // for(int i=0;i<nums.length;i=i+2){
        //     c+=nums[i];
        // }
        // return c;
        int p=0;
        int m=0;
        for(int i:nums){
            int t=Math.max(m,i+p);
            p=m;
            m=t;
        }
        return m;
    }
}