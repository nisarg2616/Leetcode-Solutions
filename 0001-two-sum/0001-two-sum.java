class Solution {
    public int[] twoSum(int[] nums, int target) {
    int[] c=new int[2];
    for(int j=0;j<=nums.length-1;j++)
    {
        for(int k=j+1;k<=nums.length-1;k++)
        {
            if((nums[k]+nums[j])==target)
            {
                c[0]=k;
                c[1]=j;
                break;
            }
        }
    }
    return c;
}
}