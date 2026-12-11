class Solution {
    public boolean isPalindrome(int x) {
     int r1=x;
     int s=0;
     int r;
     while(x>0)
     {
        r=x%10;
        s=s*10+r;
        x=x/10;
     }  
     if(s==r1)
     {
        return true;
     } 
     else
     {
        return false;
     }
    }
    public static void main()
    {
        Solution obj = new Solution();
        boolean a=obj.isPalindrome(121);
        System.out.println(a);
    }
}