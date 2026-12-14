class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer,Integer> mp=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            mp.put(nums[i],i);
        }
        for(int[] op:operations){
            int o=op[0];
            int n=op[1];
            int i=mp.get(o);
            nums[i]=n;
            mp.remove(o);
            mp.put(n,i);
        }
        return nums;
    }
}