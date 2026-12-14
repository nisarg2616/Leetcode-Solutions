class Solution {
    public int thirdMax(int[] nums) {
        /*for(int i=0;i<nums.length;i++)
        {
            for(int j=0;j<nums.length-1-i;j++)
            {
                if(nums[j]<nums[j+1])
                {
                    nums[j]=nums[j+1]+nums[j];
                    nums[j+1]=nums[j]-nums[j+1];
                    nums[j]=nums[j]-nums[j+1];
                }
            }
        }
        int max=nums[2];
        for(int k=2;k<nums.length-1;k++)
        {
            if(nums[k]==nums[k+1])
            {
                max=nums[k+1];
            }
            else
            {
                break;
            }
        }
        return max;*/
        int n=nums.length;
        if(n==1) return nums[0];
        if(n==2) return Math.max(nums[0],nums[1]);
        Set<Integer> s=new HashSet<>();
        for(int i:nums){
            s.add(i);
        }
        int l=s.size();
        List<Integer> res=new ArrayList<>(s);
        Collections.sort(res,Collections.reverseOrder());
        if(l<3) return res.get(0);
        return res.get(2);
    }    
}

