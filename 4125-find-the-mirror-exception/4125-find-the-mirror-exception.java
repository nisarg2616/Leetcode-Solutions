class Solution {
    public int findMirrorException(int[] nums) {
      int[] f=new int[101];
      for(int i=0;i<nums.length;i++){
        f[nums[i]]++;
      }  
      for(int i=0;i<nums.length;i++){
        int rev=0;
        int n=nums[i];
        while(n>0){
            rev=rev*10+n%10;
            n=n/10;
        }
        if(f[rev]==0) return nums[i];
      }
      return -1;
    }
}