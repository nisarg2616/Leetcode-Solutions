class Solution {
    public int[] sortArrayByParityII(int[] nums) {
        int[] a=new int[nums.length];
        int k=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]%2==0){
                a[k]=nums[i];
                k=k+2;
            }
        }
        int j=1;
        for(int m=0;m<nums.length;m++){
            if(nums[m]%2!=0){
                a[j]=nums[m];
                j=j+2;
            }
        }
        return a;
    }
}