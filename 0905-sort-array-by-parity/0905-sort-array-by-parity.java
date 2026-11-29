class Solution {
    public int[] sortArrayByParity(int[] nums) {
        Arrays.sort(nums);
        for(int i=0;i<nums.length;i++){
            for(int j=0;j<nums.length-1;j++){
                if(nums[j+1]%2==0 && nums[j]%2!=0){
                    int temp=nums[j+1];
                    nums[j+1]=nums[j];
                    nums[j]=temp;
                }
            }
        }
        return nums;
    }
}