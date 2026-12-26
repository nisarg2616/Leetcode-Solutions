class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> res=new ArrayList<>();
        int[] f=new int[100];
        for(int i: bulbs){
            f[i-1]++;
        }
        for(int i=0;i<100;i++){
            if(f[i]%2!=0){
                res.add(i+1);
            }
        }
        return res;
    }
}